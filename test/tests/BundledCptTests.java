package tests;
import model.*;
import org.junit.jupiter.api.Test;
import rules.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BundledCptTests {

    @Test
    void bundledCptTriggersWarning() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-8", "1234567890", "11", "Orthopedic Surgeon",
                List.of(
                        new ProcedureCode("11730", null),
                        new ProcedureCode("11732", null)
                ),
                List.of(new DiagnosisCode("L60.0"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.WARNING, result.getStatus());
    }
}
