package NonUser;

import java.time.LocalDate;

public class AppointmentReport {
    private String id, status, appointer;
    private LocalDate appointmentTime;

    public AppointmentReport(String id, String status, String appointer, LocalDate appointmentTime) {
        this.id = id;
        this.status = status;
        this.appointer = appointer;
        this.appointmentTime = appointmentTime;
    }


    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getAppointer() {
        return appointer;
    }

    public LocalDate getAppointmentTime() {
        return appointmentTime;
    }
}
