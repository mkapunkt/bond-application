package com.mkapunkt.bonds.bondservice.infrastructure.adapter.kafka;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.kafka.topics")
public record KafkaTopicProperties(String requestTopic, String responseTopic) {}
