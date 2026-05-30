import model.Claim;
import model.DiagnosisCode;
import model.ProcedureCode;

import java.util.List;
import java.util.Map;

public class SampleClaims {

    private static final Map<String, Claim> CLAIMS = Map.of(
            "CLM-VALID-001", new Claim(
                    "CLM-VALID-001", "1234567890", "11", "Orthopedic Surgeon",
                    List.of(new ProcedureCode("99213", null)),
                    List.of(new DiagnosisCode("M54.5"))
            ),
            "CLM-ICD-001", new Claim(
                    "CLM-ICD-001", "1234567890", "11", "Orthopedic Surgeon",
                    List.of(new ProcedureCode("99213", null)),
                    List.of(new DiagnosisCode("J10.1"))
            ),
            "CLM-POS-001", new Claim(
                    "CLM-POS-001", "1234567890", "11", "Cardiologist",
                    List.of(new ProcedureCode("93000", null)),
                    List.of(new DiagnosisCode("R07.9"))
            ),
            "CLM-PROV-001", new Claim(
                    "CLM-PROV-001", "1234567890", "11", "Chiropractor",
                    List.of(new ProcedureCode("99214", null)),
                    List.of(new DiagnosisCode("M54.2"))
            ),
            "CLM-ME-001", new Claim(
                    "CLM-ME-001", "1234567890", "11", "Orthopedic Surgeon",
                    List.of(
                            new ProcedureCode("11055", null),
                            new ProcedureCode("11056", null)
                    ),
                    List.of(new DiagnosisCode("L84"))
            ),
            "CLM-BUNDLE-001", new Claim(
                    "CLM-BUNDLE-001", "1234567890", "11", "Orthopedic Surgeon",
                    List.of(
                            new ProcedureCode("11730", null),
                            new ProcedureCode("11732", null)
                    ),
                    List.of(new DiagnosisCode("L60.0"))
            ),
            "CLM-MOD-001", new Claim(
                    "CLM-MOD-001", "1234567890", "11", "Orthopedic Surgeon",
                    List.of(
                            new ProcedureCode("97110", null),
                            new ProcedureCode("97110", null),
                            new ProcedureCode("97110", null),
                            new ProcedureCode("97110", null)
                    ),
                    List.of(new DiagnosisCode("M25.50"))
            ),
            "CLM-INCOMPLETE-001", new Claim(
                    "CLM-INCOMPLETE-001", "", "", "Orthopedic Surgeon",
                    List.of(),
                    List.of()
            )
    );

    public static Claim getClaimById(String id) {
        return CLAIMS.get(id);
    }

    public static List<Claim> getAllClaims() {
        return CLAIMS.values().stream().toList();
    }
}
