
package NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class FlightReport implements Serializable {

    private static final long serialVersionUID = 1L;

    private String aircraftId;
    private String severity;
    private String category;
    private String problem;
    private String observation;

    public FlightReport(String aircraftId, LocalDate severity,
                        String category, String problem,
                        String observation) {

        this.aircraftId = aircraftId;
        this.severity = severity;
        this.category = category;
        this.problem = problem;
        this.observation = observation;
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public String getSeverity() {
        return severity;
    }

    public String getCategory() {
        return category;
    }

    public String getProblem() {
        return problem;
    }

    public String getObservation() {
        return observation;
    }

    public LocalDate getFlightDate() {
        return null;
    }
}
