import java.time.Instant;

public class Main {
    public static void main(String[] args) {
        Instant timestamp = Instant.parse("2026-12-30T12:00:00Z");

        Measurement atLimit = new Measurement("S01", timestamp, 60.0);
        Measurement aboveLimit = new Measurement("S01", timestamp, 60.1);

        SRP_MeasurementValidator validator = new SRP_MeasurementValidator();
        SRP_MeasurementFormatter formatter = new SRP_MeasurementFormatter();

        System.out.println("60.0 °C έγκυρη μέτρηση: " + validator.isValid(atLimit));
        System.out.println("60.1 °C έγκυρη μέτρηση: " + validator.isValid(aboveLimit));
        System.out.println(formatter.format(atLimit));

        Measurement warm = new Measurement("S01", timestamp, 36.0);
        Measurement cold = new Measurement("S01", timestamp, -1.0);

        OCP_AlertEvaluator evaluator = new OCP_AlertEvaluator();
        OCP_AlertRule upperRule = new OCP_UpperLimitRule();
        OCP_AlertRule lowerRule = new OCP_LowerLimitRule();

        System.out.println("36.0 °C πάνω από το όριο: " + evaluator.evaluate(warm, upperRule));
        System.out.println("-1.0 °C κάτω από το όριο: " + evaluator.evaluate(cold, lowerRule));
    }
}