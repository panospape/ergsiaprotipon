public class OCP_LowerLimitRule implements OCP_AlertRule {

    @Override
    public boolean matches(Measurement measurement) {
        double temperatureCelsius = measurement.getTemperatureCelsius();
        return temperatureCelsius < 0;
    }

}
