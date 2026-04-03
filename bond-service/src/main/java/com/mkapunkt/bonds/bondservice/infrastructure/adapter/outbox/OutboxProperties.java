package com.mkapunkt.bonds.bondservice.infrastructure.adapter.outbox;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.outbox")
public record OutboxProperties(int batchSize) {}
