package NonUser;

import java.io.Serializable;

public class NavigationReport implements Serializable {
    private String reportId;
    private String reportType;
    private String priority;
    private String description;

    public NavigationReport(String reportId, String reportType, String priority, String description) {
        this.reportId = reportId;
        this.reportType = reportType;
        this.priority = priority;
        this.description = description;
    }

    public String getReportId() { return reportId; }
    public String getReportType() { return reportType; }
    public String getPriority() { return priority; }
    public String getDescription() { return description; }
}