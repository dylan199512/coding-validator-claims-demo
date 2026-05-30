package model;

import java.util.List;

public class Claim {
    private String claimId;
    private String providerNpi;
    private String placeOfService;
    private String providerType;   // NEW
    private List<ProcedureCode> procedures;
    private List<DiagnosisCode> diagnoses;

    public Claim(String claimId,
                 String providerNpi,
                 String placeOfService,
                 String providerType,
                 List<ProcedureCode> procedures,
                 List<DiagnosisCode> diagnoses) {

        this.claimId = claimId;
        this.providerNpi = providerNpi;
        this.placeOfService = placeOfService;
        this.providerType = providerType;
        this.procedures = procedures;
        this.diagnoses = diagnoses;
    }

    public String getClaimId() { return claimId; }
    public String getProviderNpi() { return providerNpi; }
    public String getPlaceOfService() { return placeOfService; }
    public String getProviderType() { return providerType; }
    public List<ProcedureCode> getProcedures() { return procedures; }
    public List<DiagnosisCode> getDiagnoses() { return diagnoses; }

    public void setProviderType(String providerType) {
        this.providerType = providerType;
    }
}
