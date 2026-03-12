package com.ojaswi.log_analytics_engine.entity;

import com.ojaswi.log_analytics_engine.entity.enums.LogLevel;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LogEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private LogLevel level;
    private String message;
    private LocalDateTime timestamp = LocalDateTime.now();
}