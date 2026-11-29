package NonUser;

import java.io.Serializable;

public class Route implements Serializable {
    private String currentPosition;
    private String destination;
    private String distance;
    private String waypoint;
    private String windInfo;
    private String speed;
    private String restrictedAreaStatus;
    private String avoidingLandsStatus;

    public Route(String currentPosition, String destination, String distance, String waypoint,
                 String windInfo, String speed, String restrictedAreaStatus, String avoidingLandsStatus) {
        this.currentPosition = currentPosition;
        this.destination = destination;
        this.distance = distance;
        this.waypoint = waypoint;
        this.windInfo = windInfo;
        this.speed = speed;
        this.restrictedAreaStatus = restrictedAreaStatus;
        this.avoidingLandsStatus = avoidingLandsStatus;
    }

    // Getters and Setters
    public String getCurrentPosition() { return currentPosition; }
    public String getDestination() { return destination; }
    public String getDistance() { return distance; }
    public String getWaypoint() { return waypoint; }
    public String getWindInfo() { return windInfo; }
    public String getSpeed() { return speed; }
    public String getRestrictedAreaStatus() { return restrictedAreaStatus; }
    public String getAvoidingLandsStatus() { return avoidingLandsStatus; }

    @Override
    public String toString() {
        return "Route{" +
                "From='" + currentPosition + '\'' +
                ", To='" + destination + '\'' +
                ", Distance='" + distance + '\'' +
                ", Waypoint='" + waypoint + '\'' +
                '}';
    }
}