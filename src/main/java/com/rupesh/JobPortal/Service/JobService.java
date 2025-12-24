package com.rupesh.JobPortal.Service;

import com.rupesh.JobPortal.DTO.JobDTO;
import com.rupesh.JobPortal.Entity.Company;
import com.rupesh.JobPortal.Entity.Job;
import com.rupesh.JobPortal.Entity.User;
import com.rupesh.JobPortal.Repository.CompanyRepository;
import com.rupesh.JobPortal.Repository.JobRepository;
import com.rupesh.JobPortal.Repository.UserRepository;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;

    public JobService(JobRepository jobRepository, ModelMapper modelMapper, UserRepository userRepository, CompanyRepository companyRepository) {
        this.jobRepository = jobRepository;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
    }


    public JobDTO createJob(JobDTO jobDTO, String email) {

        Company company = companyRepository.findById(jobDTO.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = Job.builder()
                .title(jobDTO.getTitle())
                .description(jobDTO.getDescription())
                .salary(jobDTO.getSalary())
                .location(jobDTO.getLocation())
                .company(company)
                .recuiter(user)
                .build();
        jobRepository.save(job);
        return modelMapper.map(job , JobDTO.class);
    }


    public List<JobDTO> getAllJobs() {

         return jobRepository.findAll()
                .stream()
                .map(job -> modelMapper.map(job, JobDTO.class))
                .collect(Collectors.toList());
    }


}
