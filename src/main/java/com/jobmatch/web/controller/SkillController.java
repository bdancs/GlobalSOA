package com.jobmatch.web.controller;

import com.jobmatch.domain.dto.CreateSkillDTO;
import com.jobmatch.domain.entity.Skill;
import com.jobmatch.domain.service.SkillService;
import com.jobmatch.web.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService service;
    public SkillController(SkillService s){ this.service = s; }

    @PreAuthorize("hasAnyRole('ADMIN','COMPANY')")
    @PostMapping
    public ResponseEntity<ApiResponse<Skill>> create(@RequestBody CreateSkillDTO dto){
        Skill s = service.create(dto.getName());
        return ResponseEntity.ok(new ApiResponse<>(200, "Skill criada", s));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Skill>>> list(){
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", service.list()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Skill>> get(@PathVariable Long id){
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", service.get(id)));
    }

    @PreAuthorize("hasAnyRole('ADMIN','COMPANY')")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Skill>> update(@PathVariable Long id, @RequestBody CreateSkillDTO dto){
        return ResponseEntity.ok(new ApiResponse<>(200, "Atualizada", service.update(id, dto.getName())));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
