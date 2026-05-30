package rules;

import logging.AuditLogger;
import model.Claim;
import model.ProcedureCode;
import model.DiagnosisCode;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CodingRuleEngine {

    public RuleResult validateClaim(Claim claim) {

        AuditLogger logger = new AuditLogger(claim.getClaimId());
        logger.info("Starting validation for claim " + claim.getClaimId());

        // 1. Completeness
        RuleResult completeness = checkCompleteness(claim, logger);
        if (completeness.getStatus() != RuleResult.Status.VALID) {
            return completeness;
        }

        // 2. CPT/ICD compatibility
        RuleResult compatibility = checkCptIcdCompatibility(
                claim.getProcedures(),
                claim.getDiagnoses(),
                logger
        );
        if (compatibility.getStatus() != RuleResult.Status.VALID) {
            return compatibility;
        }

        // 3. Place of service rules
        RuleResult posResult = checkPlaceOfService(claim, logger);
        if (posResult.getStatus() != RuleResult.Status.VALID) {
            return posResult;
        }

        // 4. Provider rules
        RuleResult providerResult = checkProviderType(claim, logger);
        if (providerResult.getStatus() != RuleResult.Status.VALID) {
            return providerResult;
        }

        // 5. Mutually exclusive CPT rules
        RuleResult mutuallyExclusiveResult = checkMutuallyExclusiveCpts(claim.getProcedures(), logger);
        if (mutuallyExclusiveResult.getStatus() != RuleResult.Status.VALID) {
            return mutuallyExclusiveResult;
        }

        // 6. Bundled CPT rules
        RuleResult bundledResult = checkBundledCpts(claim.getProcedures(), logger);
        if (bundledResult.getStatus() != RuleResult.Status.VALID) {
            return bundledResult;
        }

        // 7. Modifier recommendation
        RuleResult modifierResult = recommendModifier(claim.getProcedures(), logger);
        if (modifierResult.getStatus() != RuleResult.Status.VALID) {
            return modifierResult;
        }

        return new RuleResult(
                RuleResult.Status.VALID,
                "Claim passed all validation rules",
                null
        );
    }

    // ---------------------------------------------------------
    // RULE IMPLEMENTATIONS
    // ---------------------------------------------------------

    private RuleResult checkCompleteness(Claim claim, AuditLogger logger) {

        if (claim.getProviderNpi() == null || claim.getProviderNpi().isBlank()) {
            return new RuleResult(
                    RuleResult.Status.INVALID,
                    "Provider NPI is required but missing.",
                    null
            );
        }

        if (claim.getPlaceOfService() == null || claim.getPlaceOfService().isBlank()) {
            return new RuleResult(
                    RuleResult.Status.INVALID,
                    "Place of Service (POS) is required.",
                    null
            );
        }

        if (claim.getProcedures() == null || claim.getProcedures().isEmpty()) {
            return new RuleResult(
                    RuleResult.Status.INVALID,
                    "At least one CPT/HCPCS code is required.",
                    null
            );
        }

        if (claim.getDiagnoses() == null || claim.getDiagnoses().isEmpty()) {
            return new RuleResult(
                    RuleResult.Status.INVALID,
                    "At least one ICD‑10 diagnosis code is required.",
                    null
            );
        }

        return new RuleResult(RuleResult.Status.VALID, "Claim is complete", null);
    }

    private RuleResult checkCptIcdCompatibility(
            List<ProcedureCode> procedures,
            List<DiagnosisCode> diagnoses,
            AuditLogger logger) {

        RuleSet ruleSet = RuleLoader.loadRuleSet();
        List<RuleDefinition> rules = ruleSet.getCptIcdRules();

        List<String> dxCodes = diagnoses.stream()
                .map(DiagnosisCode::getIcd)
                .toList();

        for (ProcedureCode proc : procedures) {
            for (RuleDefinition rule : rules) {

                if (proc.getCpt().equals(rule.getCpt())) {

                    boolean match = dxCodes.stream()
                            .anyMatch(dx -> rule.getAllowedIcds().contains(dx));

                    if (!match) {
                        return new RuleResult(
                                RuleResult.Status.INVALID,
                                "CPT " + proc.getCpt() +
                                " requires ICD‑10 codes: " + rule.getAllowedIcds() +
                                ". Supplied: " + dxCodes,
                                null
                        );
                    }
                }
            }
        }

        return new RuleResult(RuleResult.Status.VALID, "CPT/ICD combinations are acceptable", null);
    }

    private RuleResult checkPlaceOfService(Claim claim, AuditLogger logger) {

        RuleSet ruleSet = RuleLoader.loadRuleSet();
        List<PlaceOfServiceRule> rules = ruleSet.getPlaceOfServiceRules();

        String pos = claim.getPlaceOfService();

        for (ProcedureCode proc : claim.getProcedures()) {
            for (PlaceOfServiceRule rule : rules) {

                if (proc.getCpt().equals(rule.getCpt())) {

                    if (!rule.getAllowedPos().contains(pos)) {
                        return new RuleResult(
                                RuleResult.Status.INVALID,
                                "CPT " + proc.getCpt() +
                                " cannot be billed in POS " + pos +
                                ". Allowed: " + rule.getAllowedPos(),
                                null
                        );
                    }
                }
            }
        }

        return new RuleResult(RuleResult.Status.VALID, "POS is acceptable", null);
    }

    private RuleResult checkProviderType(Claim claim, AuditLogger logger) {

        RuleSet ruleSet = RuleLoader.loadRuleSet();
        List<ProviderRule> rules = ruleSet.getProviderRules();

        String providerType = claim.getProviderType();

        for (ProcedureCode proc : claim.getProcedures()) {
            for (ProviderRule rule : rules) {

                if (proc.getCpt().equals(rule.getCpt())) {

                    if (!rule.getAllowedProviderTypes().contains(providerType)) {
                        return new RuleResult(
                                RuleResult.Status.INVALID,
                                "Provider type '" + providerType +
                                "' cannot bill CPT " + proc.getCpt() +
                                ". Allowed: " + rule.getAllowedProviderTypes(),
                                null
                        );
                    }
                }
            }
        }

        return new RuleResult(RuleResult.Status.VALID, "Provider type is acceptable", null);
    }

    private RuleResult checkMutuallyExclusiveCpts(List<ProcedureCode> procedures, AuditLogger logger) {

        RuleSet ruleSet = RuleLoader.loadRuleSet();
        List<MutuallyExclusiveRule> rules = ruleSet.getMutuallyExclusiveRules();

        Set<String> cptSet = procedures.stream()
                .map(ProcedureCode::getCpt)
                .collect(Collectors.toSet());

        for (MutuallyExclusiveRule rule : rules) {

            if (cptSet.contains(rule.getCptA()) && cptSet.contains(rule.getCptB())) {
                return new RuleResult(
                        RuleResult.Status.INVALID,
                        "CPT " + rule.getCptA() +
                        " and CPT " + rule.getCptB() +
                        " cannot be billed together.",
                        null
                );
            }
        }

        return new RuleResult(RuleResult.Status.VALID, "No mutually exclusive conflicts", null);
    }

    private RuleResult checkBundledCpts(List<ProcedureCode> procedures, AuditLogger logger) {

        RuleSet ruleSet = RuleLoader.loadRuleSet();
        List<BundledRule> rules = ruleSet.getBundledRules();

        Set<String> cptSet = procedures.stream()
                .map(ProcedureCode::getCpt)
                .collect(Collectors.toSet());

        for (BundledRule rule : rules) {

            if (cptSet.contains(rule.getPrimary())) {

                for (String bundled : rule.getBundled()) {

                    if (cptSet.contains(bundled)) {
                        return new RuleResult(
                                RuleResult.Status.WARNING,
                                "CPT " + bundled +
                                " is bundled into primary CPT " + rule.getPrimary(),
                                null
                        );
                    }
                }
            }
        }

        return new RuleResult(RuleResult.Status.VALID, "No bundled CPT issues", null);
    }

    private RuleResult recommendModifier(List<ProcedureCode> procedures, AuditLogger logger) {

        RuleSet ruleSet = RuleLoader.loadRuleSet();

        for (ModifierRuleDefinition rule : ruleSet.getModifierRules()) {

            long count = procedures.stream()
                    .filter(p -> p.getCpt().equals(rule.getCpt()))
                    .count();

            if (count >= rule.getThreshold()) {
                return new RuleResult(
                        RuleResult.Status.WARNING,
                        "Multiple units of CPT " + rule.getCpt() +
                        " billed. Modifier " + rule.getModifier() +
                        " is recommended.",
                        rule.getModifier()
                );
            }
        }

        return new RuleResult(RuleResult.Status.VALID, "No modifier recommendation", null);
    }
}
