package NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class MaintenanceInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String recordId;
    private String aircraftId;
    private LocalDate date;
    private String type;
    private String status;

    public MaintenanceInfo(String recordId, String aircraftId,
                           LocalDate date, String type, String status) {
        this.recordId = recordId;
        this.aircraftId = aircraftId;
        this.date = date;
        this.type = type;
        this.status = status;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setAircraftId(String aircraftId) {
        this.aircraftId = aircraftId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}