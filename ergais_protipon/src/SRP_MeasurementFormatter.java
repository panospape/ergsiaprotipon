import java.time.Instant;

public class SRP_MeasurementFormatter {
    public String format(Measurement measurement) {
        return measurement.getStationCode() + " | " + measurement.getTimestamp() + "|"  + measurement.getTemperatureCelsius() + "C" ;
    }

}


