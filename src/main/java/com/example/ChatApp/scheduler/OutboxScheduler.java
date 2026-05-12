package com.example.ChatApp.scheduler;

import com.example.ChatApp.domain.OutboxEvent;
import com.example.ChatApp.domain.OutboxStatus;
import com.example.ChatApp.repository.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OutboxScheduler {

    private final OutboxEventRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 5000)
    public void publishEvents() {

        List<OutboxEvent> events =
                repository.findTop100ByStatusOrderByCreatedAtAsc(
                        OutboxStatus.NEW
                );

        for (OutboxEvent event : events) {

            kafkaTemplate.send(
                    "message-created-topic",
                    event.getPayload()
            );

            event.setStatus(OutboxStatus.SENT);

            repository.save(event);
        }
    }
}
