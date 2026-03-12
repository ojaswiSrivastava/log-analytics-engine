package com.ojaswi.log_analytics_engine.controller;
import com.ojaswi.log_analytics_engine.service.LogProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logs")
public class LogController {
    private final LogProducer producer;

    public LogController(LogProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String send(@RequestBody String message) {
        producer.sendToKafka(message);
        return "Message sent to Kafka and will be saved to Postgres!";
    }
}