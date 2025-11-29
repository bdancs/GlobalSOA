package com.jobmatch.web.controller;

import com.jobmatch.domain.dto.CreateApplicationDTO;
import com.jobmatch.domain.dto.UpdateApplicationStatusDTO;
import com.jobmatch.domain.entity.Application;
import com.jobmatch.domain.service.ApplicationService;
import com.jobmatch.web.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    // Candidato (ou admin) se candidata a uma vaga
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<Application>> apply(@RequestBody CreateApplicationDTO dto) {
        Application a = service.apply(dto.getCandidateId(), dto.getJobId());
        return ResponseEntity.ok(new ApiResponse<>(200, "Candidatura enviada", a));
    }

    // Lista candidaturas de um candidato
    @PreAuthorize("hasAnyRole('ADMIN','CANDIDATE')")
    @GetMapping("/user/{candidateId}")  // <- IMPORTANTE: tem "/" aqui
    public ResponseEntity<ApiResponse<List<Application>>> byUser(@PathVariable Long candidateId) {
        return ResponseEntity.ok(
                new ApiResponse<>(200, "OK", service.byUser(candidateId))
        );
    }

    // Empresa (ou admin) atualiza o status da candidatura
    @PreAuthorize("hasAnyRole('ADMIN','COMPANY')")
    @PutMapping("/status")
    public ResponseEntity<ApiResponse<Application>> updateStatus(@RequestBody UpdateApplicationStatusDTO dto) {
        Application updated = service.updateStatus(dto.getApplicationId(), dto.getStatus());
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Status atualizado", updated)
        );
    }

    // Empresa (ou admin) exclui uma candidatura
    @PreAuthorize("hasAnyRole('ADMIN','COMPANY')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
