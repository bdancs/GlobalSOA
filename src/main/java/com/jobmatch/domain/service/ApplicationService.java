package com.jobmatch.domain.service;

import com.jobmatch.domain.entity.Application;
import com.jobmatch.domain.entity.Job;
import com.jobmatch.domain.entity.User;
import com.jobmatch.domain.enums.ApplicationStatus;
import com.jobmatch.domain.enums.RoleName;
import com.jobmatch.domain.repository.ApplicationRepository;
import com.jobmatch.domain.repository.JobRepository;
import com.jobmatch.domain.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository appRepo;
    private final UserRepository userRepo;
    private final JobRepository jobRepo;

    public ApplicationService(ApplicationRepository appRepo, UserRepository userRepo, JobRepository jobRepo) {
        this.appRepo = appRepo;
        this.userRepo = userRepo;
        this.jobRepo = jobRepo;
    }

    public Application apply(Long candidateId, Long jobId) {

        User candidate = userRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidato não encontrado"));

        //  GARANTIR QUE É UM CANDIDATO
        boolean isCandidate = candidate.getRoles().stream()
                .anyMatch(r -> r.getName() == RoleName.ROLE_CANDIDATE);

        if (!isCandidate) {
            throw new RuntimeException("Apenas candidatos podem se aplicar a vagas");
        }

        Job job = jobRepo.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Vaga não encontrada"));

        //  NÃO PERMITIR APLICAÇÃO EM VAGA INATIVA
        if (!job.isActive()) {
            throw new RuntimeException("Esta vaga não aceita mais candidaturas");
        }

        //  NÃO PERMITIR DUPLICAÇÃO
        appRepo.findByCandidateAndJob(candidate, job)
                .ifPresent(a -> {
                    throw new RuntimeException("Você já se candidatou a esta vaga");
                });

        Application app = new Application();
        app.setCandidate(candidate);
        app.setJob(job);
        app.setStatus(ApplicationStatus.PENDING);

        return appRepo.save(app);
    }

    public List<Application> byUser(Long candidateId) {
        User candidate = userRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidato não encontrado"));

        return appRepo.findByCandidate(candidate);
    }

    public Application updateStatus(Long appId, ApplicationStatus status) {
        Application app = appRepo.findById(appId)
                .orElseThrow(() -> new RuntimeException("Candidatura não encontrada"));

        app.setStatus(status);
        return appRepo.save(app);
    }

    public void delete(Long id) {
        appRepo.findById(id).orElseThrow(() -> new RuntimeException("Candidatura não encontrada"));
        appRepo.deleteById(id);
    }
}
