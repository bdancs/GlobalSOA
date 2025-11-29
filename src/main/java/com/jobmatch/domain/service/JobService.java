package com.jobmatch.domain.service;

import com.jobmatch.domain.entity.Job;
import com.jobmatch.domain.entity.User;
import com.jobmatch.domain.enums.RoleName;
import com.jobmatch.domain.repository.JobRepository;
import com.jobmatch.domain.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepo;
    private final UserRepository userRepo;

    public JobService(JobRepository jobRepo, UserRepository userRepo) {
        this.jobRepo = jobRepo;
        this.userRepo = userRepo;
    }

    public Job create(Long companyId, String title, String description, String location) {

        User company = userRepo.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));

        //  Garantir que o usuário é realmente uma empresa
        boolean isCompany = company.getRoles().stream()
                .anyMatch(r -> r.getName() == RoleName.ROLE_COMPANY);

        if (!isCompany) {
            throw new RuntimeException("Este usuário não tem permissão para criar vagas");
        }

        Job job = new Job();
        job.setCompany(company);
        job.setTitle(title);
        job.setDescription(description);
        job.setLocation(location);
        job.setActive(true);

        return jobRepo.save(job);
    }

    public List<Job> list() {
        return jobRepo.findAll();
    }

    public Job get(Long id) {
        return jobRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vaga não encontrada"));
    }

    public Job update(Long id, String title, String description, String location, boolean active) {
        Job job = get(id);

        if (title != null) job.setTitle(title);
        if (description != null) job.setDescription(description);
        if (location != null) job.setLocation(location);

        job.setActive(active);

        return jobRepo.save(job);
    }

    public void delete(Long id) {
        Job job = get(id);
        jobRepo.delete(job);
    }
}
