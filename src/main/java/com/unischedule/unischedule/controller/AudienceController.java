package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.Audience;
import com.unischedule.unischedule.repository.AudienceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audiences")
public class AudienceController {

    private final AudienceRepository audienceRepository;

    public AudienceController(AudienceRepository audienceRepository) {
        this.audienceRepository = audienceRepository;
    }

    @GetMapping
    public List<Audience> getAll() {
        return audienceRepository.findAll();
    }

    @PostMapping
    public Audience create(@RequestBody Audience audience) {
        return audienceRepository.save(audience);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        audienceRepository.deleteById(id);
    }
}