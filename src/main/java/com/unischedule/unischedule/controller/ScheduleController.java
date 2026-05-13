package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.ScheduleItem;
import com.unischedule.unischedule.repository.ScheduleItemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

    private final ScheduleItemRepository scheduleItemRepository;

    public ScheduleController(ScheduleItemRepository scheduleItemRepository) {
        this.scheduleItemRepository = scheduleItemRepository;
    }

    @GetMapping
    public List<ScheduleItem> getAll() {
        return scheduleItemRepository.findAll();
    }

    @GetMapping("/group/{groupId}")
    public List<ScheduleItem> getByGroup(@PathVariable Long groupId) {
        return scheduleItemRepository.findByGroupId(groupId);
    }

    @PostMapping
    public ScheduleItem create(@RequestBody ScheduleItem item) {
        return scheduleItemRepository.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        scheduleItemRepository.deleteById(id);
    }
}