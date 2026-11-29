package NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class ScheduleMission implements Serializable {
    protected int missionID, flightID, aircraftID, pilotID;
    protected String missionName, pilotName, flightTime;
    protected LocalDate missionDate;
    protected boolean isFlightApproved, isFlightPending;

    public ScheduleMission(int missionID, int flightID, int aircraftID, int pilotID, String missionName, String pilotName, String flightTime, LocalDate missionDate, boolean isFlightApproved, boolean isFlightPending) {
        this.missionID = missionID;
        this.flightID = flightID;
        this.aircraftID = aircraftID;
        this.pilotID = pilotID;
        this.missionName = missionName;
        this.pilotName = pilotName;
        this.flightTime = flightTime;
        this.missionDate = missionDate;
        this.isFlightApproved = isFlightApproved;
        this.isFlightPending = isFlightPending;
    }

    public int getMissionID() {
        return missionID;
    }

    public void setMissionID(int missionID) {
        this.missionID = missionID;
    }

    public int getFlightID() {
        return flightID;
    }

    public void setFlightID(int flightID) {
        this.flightID = flightID;
    }

    public int getAircraftID() {
        return aircraftID;
    }

    public void setAircraftID(int aircraftID) {
        this.aircraftID = aircraftID;
    }

    public int getPilotID() {
        return pilotID;
    }

    public void setPilotID(int pilotID) {
        this.pilotID = pilotID;
    }

    public String getMissionName() {
        return missionName;
    }

    public void setMissionName(String missionName) {
        this.missionName = missionName;
    }

    public String getPilotName() {
        return pilotName;
    }

    public void setPilotName(String pilotName) {
        this.pilotName = pilotName;
    }

    public String getFlightTime() {
        return flightTime;
    }

    public void setFlightTime(String flightTime) {
        this.flightTime = flightTime;
    }

    public LocalDate getMissionDate() {
        return missionDate;
    }

    public void setMissionDate(LocalDate missionDate) {
        this.missionDate = missionDate;
    }

    public boolean isFlightApproved() {
        return isFlightApproved;
    }

    public void setFlightApproved(boolean flightApproved) {
        isFlightApproved = flightApproved;
    }

    public boolean isFlightPending() {
        return isFlightPending;
    }

    public void setFlightPending(boolean flightPending) {
        isFlightPending = flightPending;
    }

    @Override
    public String toString() {
        return "ScheduleMission{" +
                "missionID=" + missionID +
                ", flightID=" + flightID +
                ", aircraftID=" + aircraftID +
                ", pilotID=" + pilotID +
                ", missionName='" + missionName + '\'' +
                ", pilotName='" + pilotName + '\'' +
                ", flightTime='" + flightTime + '\'' +
                ", missionDate=" + missionDate +
                ", isFlightApproved=" + isFlightApproved +
                ", isFlightPending=" + isFlightPending +
                '}';
    }
}
