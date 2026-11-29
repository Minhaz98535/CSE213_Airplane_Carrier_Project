package User;

public class Pilot {
    protected String pilotName, pilotSignName, pilotAvailabaility;
    protected int pilotId;

    public String getPilotName() {
        return pilotName;
    }

    public void setPilotName(String pilotName) {
        this.pilotName = pilotName;
    }

    public String getPilotSignName() {
        return pilotSignName;
    }

    public void setPilotSignName(String pilotSignName) {
        this.pilotSignName = pilotSignName;
    }

    public String getPilotAvailabaility() {
        return pilotAvailabaility;
    }

    public void setPilotAvailabaility(String pilotAvailabaility) {
        this.pilotAvailabaility = pilotAvailabaility;
    }

    public int getPilotId() {
        return pilotId;
    }

    public void setPilotId(int pilotId) {
        this.pilotId = pilotId;
    }

    public Pilot(String pilotName, String pilotSignName, String pilotAvailabaility, int pilotId) {
        this.pilotName = pilotName;
        this.pilotSignName = pilotSignName;
        this.pilotAvailabaility = pilotAvailabaility;
        this.pilotId = pilotId;
    }

    @Override
    public String toString() {
        return "Pilot{" +
                "pilotName='" + pilotName + '\'' +
                ", pilotSignName='" + pilotSignName + '\'' +
                ", pilotAvailabaility='" + pilotAvailabaility + '\'' +
                ", pilotId=" + pilotId +
                '}';
    }
}
