package com.jobportal.jobportalapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String jobTitle;
    private String companyName;
    private String location;
    private String jobType; // Full-time, Part-time, Contract, Internship
    private String salaryRange;
    private String jobDescription;
    private String requirements;
    private String responsibilities;
    private LocalDate applicationDeadline;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }
    public String getSalaryRange() { return salaryRange; }
    public void setSalaryRange(String salaryRange) { this.salaryRange = salaryRange; }
    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }
    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }
    public String getResponsibilities() { return responsibilities; }
    public void setResponsibilities(String responsibilities) { this.responsibilities = responsibilities; }
    public LocalDate getApplicationDeadline() { return applicationDeadline; }
    public void setApplicationDeadline(LocalDate applicationDeadline) { this.applicationDeadline = applicationDeadline; }
}

//package com.jobportal.jobportalapp.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import java.time.LocalDate;
//
//@Entity
//public class Job {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String company;
//    private String title;
//    private String location;
//    private Double salary;
//    private String type;
//    private String ago;
//    private LocalDate deadline;
//
//    // Getters and Setters
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//    public String getCompany() { return company; }
//    public void setCompany(String company) { this.company = company; }
//    public String getTitle() { return title; }
//    public void setTitle(String title) { this.title = title; }
//    public String getLocation() { return location; }
//    public void setLocation(String location) { this.location = location; }
//    public Double getSalary() { return salary; }
//    public void setSalary(Double salary) { this.salary = salary; }
//    public String getType() { return type; }
//    public void setType(String type) { this.type = type; }
//    public String getAgo() { return ago; }
//    public void setAgo(String ago) { this.ago = ago; }
//    public LocalDate getDeadline() { return deadline; }
//    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
//}