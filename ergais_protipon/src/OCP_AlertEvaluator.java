public class OCP_AlertEvaluator {

    public boolean evaluate(Measurement measurement, OCP_AlertRule rule) {
        return rule.matches(measurement);
    }
}
