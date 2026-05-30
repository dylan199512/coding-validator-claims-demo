import model.Claim;
import model.DiagnosisCode;
import model.ProcedureCode;
import rules.CodingRuleEngine;
import rules.RuleResult;

import java.util.List;

public class CodingValidatorMain {

    public static void main(String[] args) {

        CodingRuleEngine engine = new CodingRuleEngine();

        // 1. VALID claim
        Claim validClaim = new Claim(
                "CLM-VALID-001",
                "1234567890",
                "11",
                "Orthopedic Surgeon",
                List.of(new ProcedureCode("99213", null)),
                List.of(new DiagnosisCode("M54.5"))
        );
        runClaim(engine, validClaim);

        // 2. INVALID – wrong ICD
        Claim invalidIcdClaim = new Claim(
                "CLM-ICD-001",
                "1234567890",
                "11",
                "Orthopedic Surgeon",
                List.of(new ProcedureCode("99213", null)),
                List.of(new DiagnosisCode("J10.1"))
        );
        runClaim(engine, invalidIcdClaim);

        // 3. INVALID – wrong POS
        Claim invalidPosClaim = new Claim(
                "CLM-POS-001",
                "1234567890",
                "11",
                "Cardiologist",
                List.of(new ProcedureCode("93000", null)),
                List.of(new DiagnosisCode("R07.9"))
        );
        runClaim(engine, invalidPosClaim);

        // 4. INVALID – wrong provider type
        Claim invalidProviderClaim = new Claim(
                "CLM-PROV-001",
                "1234567890",
                "11",
                "Chiropractor",
                List.of(new ProcedureCode("99214", null)),
                List.of(new DiagnosisCode("M54.2"))
        );
        runClaim(engine, invalidProviderClaim);

        // 5. INVALID – mutually exclusive CPTs
        Claim mutuallyExclusiveClaim = new Claim(
                "CLM-ME-001",
                "1234567890",
                "11",
                "Orthopedic Surgeon",
                List.of(
                        new ProcedureCode("11055", null),
                        new ProcedureCode("11056", null)
                ),
                List.of(new DiagnosisCode("L84"))
        );
        runClaim(engine, mutuallyExclusiveClaim);

        // 6. WARNING – bundled CPTs
        Claim bundledClaim = new Claim(
                "CLM-BUNDLE-001",
                "1234567890",
                "11",
                "Orthopedic Surgeon",
                List.of(
                        new ProcedureCode("11730", null),
                        new ProcedureCode("11732", null)
                ),
                List.of(new DiagnosisCode("L60.0"))
        );
        runClaim(engine, bundledClaim);

        // 7. WARNING – modifier recommendation
        Claim modifierClaim = new Claim(
                "CLM-MOD-001",
                "1234567890",
                "11",
                "Orthopedic Surgeon",
                List.of(
                        new ProcedureCode("97110", null),
                        new ProcedureCode("97110", null),
                        new ProcedureCode("97110", null),
                        new ProcedureCode("97110", null)

                ),
                List.of(new DiagnosisCode("M25.50"))
        );
        runClaim(engine, modifierClaim);

        // 8. INVALID – incomplete claim
        Claim incompleteClaim = new Claim(
                "CLM-INCOMPLETE-001",
                "",
                "",
                "Orthopedic Surgeon",
                List.of(),
                List.of()
        );
        runClaim(engine, incompleteClaim);
    }

    private static void runClaim(CodingRuleEngine engine, Claim claim) {
        RuleResult result = engine.validateClaim(claim);
        System.out.println("Claim " + claim.getClaimId() + " -> " + result);
    }
}
