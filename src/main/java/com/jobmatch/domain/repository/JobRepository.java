package com.jobmatch.domain.repository;

import com.jobmatch.domain.entity.Job;
import com.jobmatch.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByCompany(User company);
}
