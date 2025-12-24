package com.rupesh.JobPortal.Controller;

import com.rupesh.JobPortal.DTO.JobDTO;
import com.rupesh.JobPortal.Service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/job")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/create")
    public ResponseEntity<JobDTO> create(@RequestBody JobDTO jobDTO , Authentication authentication)
    {
        return ResponseEntity.ok(jobService.createJob(jobDTO , authentication.getName()));
    }

    @GetMapping("/get")
    public ResponseEntity<List<JobDTO>> getJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }
}
