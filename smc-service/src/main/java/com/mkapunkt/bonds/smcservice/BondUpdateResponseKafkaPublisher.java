package com.mkapunkt.bonds.smcservice;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
class BondUpdateResponseKafkaPublisher {

  private final KafkaTemplate<String, String> kafkaTemplate;
  private final ObjectMapper objectMapper;
  private final KafkaTopicProperties kafkaTopicProperties;

  CompletableFuture<SendResult<String, String>> publish(BondUpdateResponse bondUpdateResponse) {
    try {
      String serializedValue = objectMapper.writeValueAsString(bondUpdateResponse);
      return kafkaTemplate.send(kafkaTopicProperties.responseTopic(), serializedValue);

    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }
  }

}
