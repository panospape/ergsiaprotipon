import java.time.Instant;
import   java.util.ArrayList;

public class Measurement {
    private final String stationCode ;
    private Instant timestamp   ;
    private  double temperatureCelsius ;

   public  Measurement(String stationCode, Instant timestamp, double temperatureCelsius ) {
        this.stationCode = stationCode;
        this.timestamp = timestamp;
        this.temperatureCelsius = temperatureCelsius;
   }
   public  double getTemperatureCelsius () {
       return  temperatureCelsius ;

   }
   public String getStationCode() {
       return stationCode ;
   }
    public Instant getTimestamp() {
        return timestamp ;
    }

}
