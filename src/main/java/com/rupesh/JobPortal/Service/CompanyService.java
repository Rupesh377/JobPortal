package com.rupesh.JobPortal.Service;

import com.rupesh.JobPortal.DTO.CompanyDTO;
import com.rupesh.JobPortal.Entity.Company;
import com.rupesh.JobPortal.Repository.CompanyRepository;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final ModelMapper modelMapper;

    public CompanyService(CompanyRepository companyRepository, ModelMapper modelMapper) {
        this.companyRepository = companyRepository;
        this.modelMapper = modelMapper;
    }

    public CompanyDTO createCompany(CompanyDTO companyDTO) {

        Company company = companyRepository.findByName(companyDTO.getName()).orElse(null);
        if (company == null) {
            Company company1 = Company.builder()
                    .name(companyDTO.getName())
                    .description(companyDTO.getDescription())
                    .location(companyDTO.getLocation())
                    .build();
            companyRepository.save(company1);

            return modelMapper.map(company1, CompanyDTO.class);
        }
        throw new RuntimeException("Company Exists");
    }
}
