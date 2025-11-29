package com.jobmatch.domain.repository;

import com.jobmatch.domain.entity.Application;
import com.jobmatch.domain.entity.Job;
import com.jobmatch.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByCandidate(User candidate);

    List<Application> findByJob(Job job);

    Optional<Application> findByCandidateAndJob(User candidate, Job job);
}
