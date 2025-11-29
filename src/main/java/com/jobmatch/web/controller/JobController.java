package com.jobmatch.web.controller;

import com.jobmatch.domain.dto.CreateJobDTO;
import com.jobmatch.domain.entity.Job;
import com.jobmatch.domain.entity.User;
import com.jobmatch.domain.service.JobService;
import com.jobmatch.web.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    // Agora o companyId vem do usuário logado!
    @PreAuthorize("hasAnyRole('ROLE_COMPANY','ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<ApiResponse<Job>> create(@AuthenticationPrincipal User company,
                                                   @Valid @RequestBody CreateJobDTO dto) {

        Job job = service.create(company.getId(), dto.getTitle(), dto.getDescription(), dto.getLocation());

        return ResponseEntity.ok(new ApiResponse<>(200, "Vaga criada com sucesso", job));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Job>>> list() {
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", service.list()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Job>> get(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", service.get(id)));
    }

    @PreAuthorize("hasAnyRole('COMPANY','ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Job>> update(@PathVariable Long id,
                                                   @Valid @RequestBody CreateJobDTO dto,
                                                   @RequestParam(defaultValue = "true") boolean active) {

        Job job = service.update(id, dto.getTitle(), dto.getDescription(), dto.getLocation(), active);

        return ResponseEntity.ok(new ApiResponse<>(200, "Vaga atualizada", job));
    }

    @PreAuthorize("hasAnyRole('COMPANY','ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
