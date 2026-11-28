
package NonUser;

import java.time.LocalDate;

public class FlightReport {

    private String destination;
    private LocalDate flightDate;
    private String departureTime;
    private String arrivalTime;
    private String observations;

    public FlightReport(
            String destination,
            LocalDate flightDate,
            String departureTime,
            String arrivalTime,
            String observations
    ) {
        this.destination = destination;
        this.flightDate = flightDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.observations = observations;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getFlightDate() {
        return flightDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getObservations() {
        return observations;
    }
}
