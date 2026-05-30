package rules;

import java.util.List;

public class RuleDefinition {
    private String cpt;
    private List<String> allowedIcds;

    public String getCpt() {
        return cpt;
    }

    public List<String> getAllowedIcds() {
        return allowedIcds;
    }
}
