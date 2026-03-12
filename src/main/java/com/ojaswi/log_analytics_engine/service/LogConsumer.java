package com.ojaswi.log_analytics_engine.service;
import com.ojaswi.log_analytics_engine.entity.LogEntry;
import com.ojaswi.log_analytics_engine.entity.enums.LogLevel;
import com.ojaswi.log_analytics_engine.repository.LogRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.stereotype.Service;
import org.springframework.util.backoff.FixedBackOff;

@Service
public class LogConsumer {
    private final LogRepository repository;

    public LogConsumer(LogRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "logs-topic", groupId = "log-group")
    public void listen(String message) {
        if (message.toLowerCase().contains("fail")) {
            throw new RuntimeException("Simulated processing failure for message: " + message);
        }

        LogEntry entry = new LogEntry();
        entry.setLevel(LogLevel.INFO);
        entry.setMessage(message);
        repository.save(entry);
    }

    @Bean
    public DefaultErrorHandler errorHandler(KafkaTemplate<Object, Object> template) {
        // Moves failed messages to "logs-topic.DLT"
        DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(template);

        // Retries 3 times with a 2-second delay between each attempt
        return new DefaultErrorHandler(recoverer, new FixedBackOff(2000L, 3));
    }
}