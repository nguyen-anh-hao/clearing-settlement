package com.exchange.settlement.config;

import io.confluent.kafka.serializers.AbstractKafkaSchemaSerDeConfig;
import io.confluent.kafka.serializers.KafkaAvroSerializer;
import io.confluent.kafka.serializers.subject.RecordNameStrategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/** Confluent Avro serializer framing outbox payloads (magic byte + schema id + Avro);
* subject naming uses {@link RecordNameStrategy} because the topic is unknown at write time. */
@Configuration
public class OutboxAvroConfig {

    @Value("${app.accounting.schema-registry-url:http://localhost:8081}")
    private String schemaRegistryUrl;

    @Bean
    public KafkaAvroSerializer outboxAvroSerializer() {
        Map<String, Object> props = new HashMap<>();
        props.put(AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG, schemaRegistryUrl);
        props.put(AbstractKafkaSchemaSerDeConfig.VALUE_SUBJECT_NAME_STRATEGY,
                RecordNameStrategy.class.getName());
        props.put(AbstractKafkaSchemaSerDeConfig.AUTO_REGISTER_SCHEMAS, true);
        props.put(AbstractKafkaSchemaSerDeConfig.USE_LATEST_VERSION, true);

        KafkaAvroSerializer serializer = new KafkaAvroSerializer();
        serializer.configure(props, false);
        return serializer;
    }
}
