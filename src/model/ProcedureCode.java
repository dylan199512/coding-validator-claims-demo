package model;

public class ProcedureCode {
    private String cpt;
    private String modifier;

    public ProcedureCode(String cpt, String modifier) {
        this.cpt = cpt;
        this.modifier = modifier;
    }

    public String getCpt() { return cpt; }
    public String getModifier() { return modifier; }
}
