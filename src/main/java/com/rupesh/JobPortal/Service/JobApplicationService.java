package com.rupesh.JobPortal.Service;

import com.rupesh.JobPortal.DTO.JobApplicationDTO;
import com.rupesh.JobPortal.DTO.UpdateApplicationStatusDTO;
import com.rupesh.JobPortal.Entity.ApplicationStatus;
import com.rupesh.JobPortal.Entity.Job;
import com.rupesh.JobPortal.Entity.JobApplication;
import com.rupesh.JobPortal.Entity.User;
import com.rupesh.JobPortal.Repository.JobApplicationRepository;
import com.rupesh.JobPortal.Repository.JobRepository;
import com.rupesh.JobPortal.Repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JobApplicationService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final ModelMapper modelMapper;

    public JobApplicationService(UserRepository userRepository, JobRepository jobRepository, JobApplicationRepository jobApplicationRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.jobApplicationRepository = jobApplicationRepository;
        this.modelMapper = modelMapper;
    }


    public JobApplicationDTO applyForJob(Long jobId, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (jobApplicationRepository.existsByUserIdAndJobId(user.getId(), jobId)) {
            throw new RuntimeException("Already applied");
        }
        JobApplication application = JobApplication.builder()
                .user(user)
                .job(job)
                .status(ApplicationStatus.PENDING)
                .appliedAt(LocalDateTime.now())
                .build();

        jobApplicationRepository.save(application);
        return mapToDTO(application);
    }
    private JobApplicationDTO mapToDTO(JobApplication application) {
        return new JobApplicationDTO(
                application.getId(),
                application.getJob().getId(),
                application.getJob().getTitle(),
                application.getStatus(),
                application.getAppliedAt()
        );
    }


    public List<JobApplicationDTO> getMyApplications(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return jobApplicationRepository.findByUserId(user.getId()).stream().map(jobApplication
                -> modelMapper.map(jobApplication , JobApplicationDTO.class)).toList();
    }


    public List<JobApplicationDTO> getApplicationForJob(Long jobId, String email) {

        User recruiter = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("Recruiter not found"));

        Job job=jobRepository.findById(jobId).orElseThrow(()-> new RuntimeException("Job not Found"));

        if(!job.getRecuiter().getId().equals(recruiter.getId())){
            throw new RuntimeException("unauthorized access");
        }
        return jobApplicationRepository.findByJobId(jobId).stream().map(
                jobApplication -> modelMapper.map(jobApplication , JobApplicationDTO.class)).toList();
    }


    public  UpdateApplicationStatusDTO updateStatus(Long applicationId, ApplicationStatus status, String email) {

        User recruiter = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("Recruiter not found"));

        JobApplication application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        if (!application.getJob().getRecuiter().getId().equals(recruiter.getId())) {
            throw new RuntimeException("Unauthorized action");
        }

        application.setStatus(status);
        jobApplicationRepository.save(application);
        return modelMapper.map(application , UpdateApplicationStatusDTO.class);

    }
}
