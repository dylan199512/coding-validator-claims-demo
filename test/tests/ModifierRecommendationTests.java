package tests;
import model.*;
import org.junit.jupiter.api.Test;
import rules.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ModifierRecommendationTests {

    @Test
    void modifierRecommendedWhenThresholdMet() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-9", "1234567890", "11", "Orthopedic Surgeon",
                List.of(
                        new ProcedureCode("97110", null),
                        new ProcedureCode("97110", null),
                        new ProcedureCode("97110", null),
                        new ProcedureCode("97110", null)
                ),
                List.of(new DiagnosisCode("M25.50"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.WARNING, result.getStatus());
    }
}
