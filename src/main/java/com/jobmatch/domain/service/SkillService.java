package com.jobmatch.domain.service;

import com.jobmatch.domain.entity.Skill;
import com.jobmatch.domain.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {
    private final SkillRepository repo;
    public SkillService(SkillRepository r){ this.repo = r; }

    public Skill create(String name){
        repo.findByName(name).ifPresent(s -> { throw new RuntimeException("Skill já existe"); });
        Skill s = new Skill(); s.setName(name);
        return repo.save(s);
    }

    public List<Skill> list(){ return repo.findAll(); }

    public Skill get(Long id){
        return repo.findById(id).orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Skill não encontrada"));
    }

    public Skill update(Long id, String name){
        Skill s = get(id);
        s.setName(name);
        return repo.save(s);
    }

    public void deleteById(Long id){
        get(id);
        repo.deleteById(id);
    }
}
