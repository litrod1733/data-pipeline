package com.ezfillstack.data_pipeline.repository;

import com.ezfillstack.data_pipeline.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
