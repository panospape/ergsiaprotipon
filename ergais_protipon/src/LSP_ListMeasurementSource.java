import java.util.List;
import java.util.ArrayList;

public class LSP_ListMeasurementSource implements LSP_MeasurementSource {


    @Override
    public Measurement getLatestMeasurement() {
        return null;
    }
    private final List<Measurement> measurements = new Arraylist<>();
}
