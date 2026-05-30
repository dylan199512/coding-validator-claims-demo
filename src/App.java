import java.util.List;
import java.util.Scanner;

import model.Claim;
import model.DiagnosisCode;
import model.ProcedureCode;

import rules.CodingRuleEngine;
import rules.RuleResult;

public class App {
    public static void main(String[] args) {

        System.out.println("=== Coding Validator App ===");
        System.out.println("Loading rules...");

        CodingRuleEngine engine = new CodingRuleEngine();

        System.out.println("Engine ready.");
        System.out.println("Enter CPT and ICD to validate.");
        System.out.println("Type 'exit' to quit.\n");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("CPT: ");
            String cpt = scanner.nextLine();

            if (cpt.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.print("ICD: ");
            String icd = scanner.nextLine();

            if (icd.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            Claim claim = new Claim(
                "CLI-TEST",
                "1234567890",
                "11",
                "MD",
                List.of(new ProcedureCode(cpt, null)),
                List.of(new DiagnosisCode(icd))
            );

            RuleResult result = engine.validateClaim(claim);
            System.out.println("Result: " + result.getStatus());
            System.out.println();
        }

        scanner.close();
    }
}

