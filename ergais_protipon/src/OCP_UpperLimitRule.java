public class OCP_UpperLimitRule implements OCP_AlertRule {

    @Override
    public boolean matches(Measurement measurement) {
        double temperatureCelsius = measurement.getTemperatureCelsius();
        return temperatureCelsius > 35 ;
    }

}
