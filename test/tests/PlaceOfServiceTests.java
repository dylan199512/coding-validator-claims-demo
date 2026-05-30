package tests;
import model.*;
import org.junit.jupiter.api.Test;
import rules.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlaceOfServiceTests {

    @Test
    void invalidPosFails() {
        CodingRuleEngine engine = new CodingRuleEngine();

        Claim claim = new Claim(
                "TEST-5", "1234567890", "11", "Cardiologist",
                List.of(new ProcedureCode("93000", null)),
                List.of(new DiagnosisCode("R07.9"))
        );

        RuleResult result = engine.validateClaim(claim);
        assertEquals(RuleResult.Status.INVALID, result.getStatus());
    }
}
