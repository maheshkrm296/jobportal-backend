package com.jobportal.jobportalapp.repository;

import com.jobportal.jobportalapp.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
@Query("SELECT j FROM Job j WHERE " +
        "(:jobTitle IS NULL OR LOWER(j.jobTitle) LIKE LOWER(CONCAT('%', :jobTitle, '%'))) AND " +
        "(:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
        "(:jobType IS NULL OR j.jobType = :jobType) AND " +
        "(:salaryRange IS NULL OR LOWER(j.salaryRange) LIKE LOWER(CONCAT('%', :salaryRange, '%')))")
    List<Job> filterJobs(
            @Param("jobTitle") String jobTitle,
            @Param("location") String location,
            @Param("jobType") String jobType,
            @Param("salaryRange") String salaryRange
    );
}

//package com.jobportal.jobportalapp.repository;
//
//import com.jobportal.jobportalapp.model.Job;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import java.util.List;
//
//public interface JobRepository extends JpaRepository<Job, Long> {
//    @Query("SELECT j FROM Job j WHERE " +
//            "(:jobTitle IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :jobTitle, '%'))) AND " +
//            "(:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
//            "(:jobType IS NULL OR j.type = :jobType) AND " +
//            "(:salaryRange IS NULL OR j.salary <= :salaryRange)")
//    List<Job> filterJobs(
//            @Param("jobTitle") String jobTitle,
//            @Param("location") String location,
//            @Param("jobType") String jobType,
//            @Param("salaryRange") Double salaryRange);
//}
