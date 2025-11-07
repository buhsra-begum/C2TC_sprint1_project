package com.tnsif.PlacementService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "placementdb")
public class Placement {

    @Id
    @Column(name = "placement_id")
    private int placementId;

    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "role", nullable = false)
    private String role;

    @Column(name = "package_offered")
    private double packageOffered;

    @Column(name = "qualification")
    private String qualification;

    @Column(name = "date_of_drive")
    private LocalDate dateOfDrive;

    @Column(name = "location")
    private String location;

    public Placement() {
    }

    public Placement(int placementId, String companyName, String role, double packageOffered,
                     String qualification, LocalDate dateOfDrive, String location) {
        this.placementId = placementId;
        this.companyName = companyName;
        this.role = role;
        this.packageOffered = packageOffered;
        this.qualification = qualification;
        this.dateOfDrive = dateOfDrive;
        this.location = location;
    }

    public int getPlacementId() {
        return placementId;
    }

    public void setPlacementId(int placementId) {
        this.placementId = placementId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getPackageOffered() {
        return packageOffered;
    }

    public void setPackageOffered(double packageOffered) {
        this.packageOffered = packageOffered;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public LocalDate getDateOfDrive() {
        return dateOfDrive;
    }

    public void setDateOfDrive(LocalDate dateOfDrive) {
        this.dateOfDrive = dateOfDrive;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Placement{" +
                "placementId=" + placementId +
                ", companyName='" + companyName + '\'' +
                ", role='" + role + '\'' +
                ", packageOffered=" + packageOffered +
                ", qualification='" + qualification + '\'' +
                ", dateOfDrive=" + dateOfDrive +
                ", location='" + location + '\'' +
                '}';
    }
}
