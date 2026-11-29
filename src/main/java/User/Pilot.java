package User;

import java.io.Serializable;
import java.time.LocalDate;

public class Pilot extends User implements Serializable {
    protected String licenseNo;
    protected int assignedAircraftId;

    public Pilot(String fullName, String email, String password, String mobileNo, String gender, String role, LocalDate dateOfBirth, int userId, String licenseNo, int assignedAircraftId) {
        super(fullName, email, password, mobileNo, gender, role, dateOfBirth, userId);
        this.licenseNo = licenseNo;
        this.assignedAircraftId = assignedAircraftId;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
    }

    public int getAssignedAircraftId() {
        return assignedAircraftId;
    }

    @Override
    public String toString() {
        return "Pilot{" +
                "licenseNo='" + licenseNo + '\'' +
                ", assignedAircraftId=" + assignedAircraftId +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", mobileNo='" + mobileNo + '\'' +
                ", gender='" + gender + '\'' +
                ", role='" + role + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", userId=" + userId +
                '}';
    }
}
