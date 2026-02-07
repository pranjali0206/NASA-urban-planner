package models;

import java.sql.Timestamp;

public class Project {
    private Integer projectId;
    private User user;
    private Location location;
    private String projectName;
    private String projectType; // values: residential, commercial, mixed
    private String status;      // values: planning, ongoing, completed
    private Boolean sustainabilityPassport;
    private Timestamp createdAt;

    // --- Getters and Setters ---
    public Integer getProjectId() {
        return projectId;
    }
    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }

    public String getProjectName() {
        return projectName;
    }
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectType() {
        return projectType;
    }
    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(Strin
