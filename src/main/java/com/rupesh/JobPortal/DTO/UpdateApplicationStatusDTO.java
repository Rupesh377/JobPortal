package com.rupesh.JobPortal.DTO;

import com.rupesh.JobPortal.Entity.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateApplicationStatusDTO {

    private ApplicationStatus status;
}
