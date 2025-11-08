package com.tnsif.placementservice.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "placement")
public class Placement {

    @Id
    @Column(name = "placement_id")
    private int placementId;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "college_name")
    private String collegeName;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "package_offered")
    private double packageOffered;

    @Column(name = "job_role")
    private String jobRole;

    @Column(name = "placement_date")
    private String placementDate;

    // Default constructor
    public Placement() {}

    // Parameterized constructor
    public Placement(int placementId, String studentName, String collegeName, String companyName,
                     double packageOffered, String jobRole, String placementDate) {
        this.placementId = placementId;
        this.studentName = studentName;
        this.collegeName = collegeName;
        this.companyName = companyName;
        this.packageOffered = packageOffered;
        this.jobRole = jobRole;
        this.placementDate = placementDate;
    }

    // Getters and Setters
    public int getPlacementId() { return placementId; }
    public void setPlacementId(int placementId) { this.placementId = placementId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public double getPackageOffered() { return packageOffered; }
    public void setPackageOffered(double packageOffered) { this.packageOffered = packageOffered; }

    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }

    public String getPlacementDate() { return placementDate; }
    public void setPlacementDate(String placementDate) { this.placementDate = placementDate; }

    @Override
    public String toString() {
        return "Placement [placementId=" + placementId + ", studentName=" + studentName +
                ", collegeName=" + collegeName + ", companyName=" + companyName +
                ", packageOffered=" + packageOffered + ", jobRole=" + jobRole +
                ", placementDate=" + placementDate + "]";
    }
}