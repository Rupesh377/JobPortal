package com.rupesh.JobPortal.Controller;

import com.rupesh.JobPortal.DTO.JobApplicationDTO;
import com.rupesh.JobPortal.DTO.UpdateApplicationStatusDTO;
import com.rupesh.JobPortal.Service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recruiter")
public class RecruiterController {

    private final JobApplicationService jobApplicationService;

    public RecruiterController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    @GetMapping("/jobs/{jobId}/applications")
    public ResponseEntity<List<JobApplicationDTO>> viewApplication(@PathVariable Long jobId , Authentication authentication)
    {
        return ResponseEntity.ok(jobApplicationService.getApplicationForJob(jobId , authentication.getName()));
    }

    @PutMapping("/applications/{applicationId}")
    public ResponseEntity<UpdateApplicationStatusDTO> updateStatus(@PathVariable Long applicationId , @RequestBody UpdateApplicationStatusDTO statusDTO, Authentication authentication)
    {
        return ResponseEntity.ok(jobApplicationService.updateStatus(applicationId , statusDTO.getStatus() , authentication.getName()));
    }
}
