package tests;
import model.*;
import org.junit.jupiter.api.Test;
import rules.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MutuallyExclusiveTests {

    @Test
    void mutuallyExclusiveCptsFail() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-7", "1234567890", "11", "Orthopedic Surgeon",
                List.of(
                        new ProcedureCode("11055", null),
                        new ProcedureCode("11056", null)
                ),
                List.of(new DiagnosisCode("L84"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.INVALID, result.getStatus());
    }
}
