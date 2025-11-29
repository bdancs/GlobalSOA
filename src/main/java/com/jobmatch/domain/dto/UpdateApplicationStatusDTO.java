package com.jobmatch.domain.dto;

import com.jobmatch.domain.enums.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateApplicationStatusDTO {

    @NotNull(message = "O ID da candidatura é obrigatório")
    private Long applicationId;

    @NotNull(message = "O status é obrigatório")
    private ApplicationStatus status;

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }
}
