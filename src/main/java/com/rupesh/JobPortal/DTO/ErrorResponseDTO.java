package com.rupesh.JobPortal.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorResponseDTO {

        private String message;
        private int status;
        private LocalDateTime timestamp;
}
