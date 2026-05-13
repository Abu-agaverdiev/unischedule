package com.unischedule.unischedule.repository;

import com.unischedule.unischedule.entity.ScheduleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScheduleItemRepository extends JpaRepository<ScheduleItem, Long> {
    List<ScheduleItem> findByGroupId(Long groupId);
}