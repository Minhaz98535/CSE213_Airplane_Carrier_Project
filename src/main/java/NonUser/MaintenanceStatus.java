
package NonUser;

import java.io.Serializable;
import java.time.LocalDateTime;

public class MaintenanceStatus implements Serializable {

    private static final long serialVersionUID = 1L;

    private String aircraftId;
    private String previousStatus;
    private String newStatus;
    private String remarks;
    private LocalDateTime updateTime;

    public MaintenanceStatus(String aircraftId,
                             String previousStatus,
                             String newStatus,
                             String remarks,
                             LocalDateTime updateTime) {

        this.aircraftId = aircraftId;
        this.previousStatus = previousStatus;
        this.newStatus = newStatus;
        this.remarks = remarks;
        this.updateTime = updateTime;
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public String getPreviousStatus() {
        return previousStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setAircraftId(String aircraftId) {
        this.aircraftId = aircraftId;
    }

    public void setPreviousStatus(String previousStatus) {
        this.previousStatus = previousStatus;
    }

    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
