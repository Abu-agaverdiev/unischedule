package com.unischedule.unischedule.controller;

import com.unischedule.unischedule.entity.Group;
import com.unischedule.unischedule.repository.GroupRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupRepository groupRepository;

    public GroupController(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @GetMapping
    public List<Group> getAll() {
        return groupRepository.findAll();
    }

    @PostMapping
    public Group create(@RequestBody Group group) {
        return groupRepository.save(group);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        groupRepository.deleteById(id);
    }
}