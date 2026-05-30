package tests;
import model.*;
import org.junit.jupiter.api.Test;
import rules.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CompletenessTests {

    @Test
    void missingNpiFails() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-1", "", "11", "Orthopedic Surgeon",
                List.of(new ProcedureCode("99213", null)),
                List.of(new DiagnosisCode("M54.5"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.INVALID, result.getStatus());
    }

    @Test
    void missingProceduresFails() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-2", "1234567890", "11", "Orthopedic Surgeon",
                List.of(),
                List.of(new DiagnosisCode("M54.5"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.INVALID, result.getStatus());
    }
}
