package rules;

import java.util.List;

public class ProviderRule {
    private String cpt;
    private List<String> allowedProviderTypes;

    public String getCpt() {
        return cpt;
    }

    public List<String> getAllowedProviderTypes() {
        return allowedProviderTypes;
    }
}
