package rules;

import java.util.List;

public class RuleSet {

    private List<RuleDefinition> cptIcdRules;
    private List<PlaceOfServiceRule> placeOfServiceRules;
    private List<ProviderRule> providerRules;
    private List<MutuallyExclusiveRule> mutuallyExclusiveRules;
    private List<BundledRule> bundledRules;
    private List<ModifierRuleDefinition> modifierRules;

    public List<RuleDefinition> getCptIcdRules() {
        return cptIcdRules;
    }

    public List<PlaceOfServiceRule> getPlaceOfServiceRules() {
        return placeOfServiceRules;
    }

    public List<ProviderRule> getProviderRules() {
        return providerRules;
    }

    public List<MutuallyExclusiveRule> getMutuallyExclusiveRules() {
        return mutuallyExclusiveRules;
    }

    public List<BundledRule> getBundledRules() {
        return bundledRules;
    }

    public List<ModifierRuleDefinition> getModifierRules() {
        return modifierRules;
    }
}
