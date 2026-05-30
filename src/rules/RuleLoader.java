package rules;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RuleLoader {

    public static RuleSet loadRuleSet() {
        try {
            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(
                    RuleLoader.class.getClassLoader()
                            .getResourceAsStream("rules/rules.json"),
                    RuleSet.class
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to load rules.json", e);
        }
    }
}


