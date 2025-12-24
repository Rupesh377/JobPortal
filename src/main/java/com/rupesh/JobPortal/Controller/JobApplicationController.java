package com.rupesh.JobPortal.Controller;

import com.rupesh.JobPortal.DTO.JobApplicationDTO;
import com.rupesh.JobPortal.Service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    public JobApplicationController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    @PostMapping("/{jobId}")
    public ResponseEntity<JobApplicationDTO> apply(@PathVariable Long jobId,
                                                      Authentication authentication) {
        return ResponseEntity.ok(
                jobApplicationService.applyForJob(jobId, authentication.getName())
        );
    }

    @GetMapping("/my")
    public ResponseEntity<List<JobApplicationDTO>> myApplications(Authentication authentication) {
        return ResponseEntity.ok(
                jobApplicationService.getMyApplications(authentication.getName())
        );
    }
}
