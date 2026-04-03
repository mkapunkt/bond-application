package com.mkapunkt.bonds.smcservice;

import java.util.concurrent.ExecutionException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
class BondUpdateRequestKafkaListener {

  private final SmcProcessingService smcProcessingService;
  private final BondUpdateResponseKafkaPublisher bondUpdateResponseKafkaPublisher;

  @KafkaListener(
    topics = "${app.kafka.topics.request-topic}",
    concurrency = "${spring.kafka.listener.concurrency:3}")
  void consume(BondUpdateRequest bondUpdateRequest) {
    log.info("received Bond Update request: {}", bondUpdateRequest);
    try {
      // Block until broker ack/failure
      BondUpdateResponse response = smcProcessingService.process(bondUpdateRequest);
      SendResult<String, String> sendResult = bondUpdateResponseKafkaPublisher.publish(response).get();
      log.info("Published update response: {}", sendResult.getProducerRecord().value());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt(); // preserve interrupt status
      throw new RuntimeException("Interrupted while publishing BondUpdateResponse", e);
    } catch (ExecutionException e) {
      // unwrap root cause if present
      Throwable cause = e.getCause() != null ? e.getCause() : e;
      throw new RuntimeException("Failed to publish BondUpdateResponse", cause);
    }
  }
}
