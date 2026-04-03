package com.mkapunkt.bonds.bondservice.infrastructure.adapter.outbox;

import com.mkapunkt.bonds.bondservice.infrastructure.adapter.kafka.KafkaTopicProperties;
import com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence.BondEventOutboxEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class BondEventOutboxPublisher {

  private final KafkaTopicProperties kafkaTopicProperties;
  private final BondEventOutboxProcessingService bondEventOutboxProcessingService;
  private final KafkaTemplate<String, String> kafkaTemplate;
  private final OutboxProperties outboxProperties;

  @Scheduled(
    fixedDelayString = "${app.outbox.publish-interval-seconds:30}",
    timeUnit = TimeUnit.SECONDS
  )
  public void publish() {
    List<BondEventOutboxEntity> eventsToPublish = bondEventOutboxProcessingService.fetchAndMarkProcessing(outboxProperties.batchSize());
    List<BondEventOutboxEntity> publishedEvents = new ArrayList<>();
    for (BondEventOutboxEntity bondEventOutboxEntity : eventsToPublish) {
      try {
         kafkaTemplate
           .send(kafkaTopicProperties.requestTopic(), bondEventOutboxEntity.getBondId(), bondEventOutboxEntity.getPayload())
           .get();
        publishedEvents.add(bondEventOutboxEntity);
        log.info("published events: {}", publishedEvents);
      } catch (InterruptedException e) {
        throw new RuntimeException(e);
      } catch (ExecutionException e) {
        throw new RuntimeException(e);
      }
    }
    if (publishedEvents.isEmpty()) {
      return;
    }
    bondEventOutboxProcessingService.markPublished(publishedEvents);
  }

}
