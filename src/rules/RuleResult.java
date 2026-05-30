package rules;

public class RuleResult {

    public enum Status {
        VALID,
        INVALID,
        WARNING
    }

    private Status status;
    private String message;
    private String recommendedModifier;

    public RuleResult(Status status, String message, String recommendedModifier) {
        this.status = status;
        this.message = message;
        this.recommendedModifier = recommendedModifier;
    }

    public Status getStatus() { return status; }
    public String getMessage() { return message; }
    public String getRecommendedModifier() { return recommendedModifier; }

    @Override
    public String toString() {
        return "Status=" + status +
               ", message='" + message + "'" +
               (recommendedModifier != null ? ", recommendedModifier=" + recommendedModifier : "");
    }
}
