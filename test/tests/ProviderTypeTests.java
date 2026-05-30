package tests;
import model.*;
import org.junit.jupiter.api.Test;
import rules.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProviderTypeTests {

    @Test
    void chiropractorCannotBill99214() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-6", "1234567890", "11", "Chiropractor",
                List.of(new ProcedureCode("99214", null)),
                List.of(new DiagnosisCode("M54.2"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.INVALID, result.getStatus());
    }
}
