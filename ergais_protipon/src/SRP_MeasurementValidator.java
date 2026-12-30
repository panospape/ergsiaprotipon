import java.time.Instant;

public class SRP_MeasurementValidator  {
    public boolean isValid(Measurement measurement){
        String stationCode = measurement.getStationCode();
        double temperatureCelsius = measurement.getTemperatureCelsius() ;
        Instant timestamp = measurement.getTimestamp();
        if (temperatureCelsius >= -50 && temperatureCelsius <= 60){
            return true;
        }
        return false;

    }

}


