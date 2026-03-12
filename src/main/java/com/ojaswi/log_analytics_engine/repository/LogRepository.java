package com.ojaswi.log_analytics_engine.repository;

import com.ojaswi.log_analytics_engine.entity.LogEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends JpaRepository<LogEntry, Long> {
}