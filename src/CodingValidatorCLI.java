import model.Claim;
import model.DiagnosisCode;
import model.ProcedureCode;
import rules.CodingRuleEngine;
import rules.RuleResult;

import java.util.List;

public class CodingValidatorCLI {

    public static void main(String[] args) {

        if (args.length == 0) {
            printHelp();
            return;
        }

        switch (args[0]) {

            case "--all":
                runAllClaims();
                break;

            case "--claim":
                if (args.length < 2) {
                    System.out.println("Missing claim ID. Example: --claim CLM-VALID-001");
                    return;
                }
                runSingleClaim(args[1]);
                break;

            case "--help":
            default:
                printHelp();
                break;
        }
    }

    private static void printHelp() {
        System.out.println("\nCoding Validator CLI");
        System.out.println("---------------------");
        System.out.println("Usage:");
        System.out.println("  --all                 Validate all sample claims");
        System.out.println("  --claim <id>          Validate a single sample claim");
        System.out.println("  --help                Show this help menu\n");
    }

    private static void runSingleClaim(String id) {
        Claim claim = SampleClaims.getClaimById(id);

        if (claim == null) {
            System.out.println("Unknown claim ID: " + id);
            return;
        }

        CodingRuleEngine engine = new CodingRuleEngine();
        RuleResult result = engine.validateClaim(claim);

        System.out.println("Claim " + id + " -> " + result);
    }

    private static void runAllClaims() {
        CodingRuleEngine engine = new CodingRuleEngine();

        for (Claim claim : SampleClaims.getAllClaims()) {
            RuleResult result = engine.validateClaim(claim);
            System.out.println("Claim " + claim.getClaimId() + " -> " + result);
        }
    }
}
