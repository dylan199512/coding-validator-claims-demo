package tests;
import model.*;
import org.junit.jupiter.api.Test;
import rules.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CptIcdCompatibilityTests {

    @Test
    void validCptIcdPasses() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-3", "1234567890", "11", "Orthopedic Surgeon",
                List.of(new ProcedureCode("99213", null)),
                List.of(new DiagnosisCode("M54.5"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.VALID, result.getStatus());
    }

    @Test
    void invalidIcdFails() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-4", "1234567890", "11", "Orthopedic Surgeon",
                List.of(new ProcedureCode("99213", null)),
                List.of(new DiagnosisCode("J10.1"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.INVALID, result.getStatus());
    }
}
