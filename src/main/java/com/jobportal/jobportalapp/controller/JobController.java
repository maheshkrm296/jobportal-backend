//package com.jobportal.jobportalapp.controller;
//
//import com.jobportal.jobportalapp.model.Job;
//import com.jobportal.jobportalapp.repository.JobRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/jobs")
//public class JobController {
//
//    @Autowired
//    private JobRepository jobRepository;
//
//    // Get all jobs
//    @GetMapping
//    public ResponseEntity<List<Job>> getAllJobs() {
//        return ResponseEntity.ok(jobRepository.findAll());
//    }
//
//    // Create a new job
//    @PostMapping
//    public ResponseEntity<Job> createJob(@RequestBody Job job) {
//        return ResponseEntity.ok(jobRepository.save(job));
//    }
//
//    // Filter jobs
//    @GetMapping("/filter")
//    public ResponseEntity<List<Job>> filterJobs(
//            @RequestParam(required = false) String jobTitle,
//            @RequestParam(required = false) String location,
//            @RequestParam(required = false) String cityType,
//            @RequestParam(required = false) String salaryRange) {
//        return ResponseEntity.ok(jobRepository.filterJobs(jobTitle,location, cityType, salaryRange));
//    }
//}

package com.jobportal.jobportalapp.controller;

import com.jobportal.jobportalapp.model.Job;
import com.jobportal.jobportalapp.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    @Autowired
    private JobRepository jobRepository;

    // Get all jobs
    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobRepository.findAll());
    }

    // Create a new job
    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job) {
        return ResponseEntity.ok(jobRepository.save(job));
    }

    // Filter jobs
    @GetMapping("/filter")
    public ResponseEntity<List<Job>> filterJobs(
            @RequestParam(required = false) String jobTitle,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String jobType,
            @RequestParam(required = false) String salaryRange) {
        return ResponseEntity.ok(jobRepository.filterJobs(jobTitle, location, jobType, salaryRange));
    }
}