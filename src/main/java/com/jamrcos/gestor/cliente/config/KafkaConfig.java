package com.jamrcos.gestor.cliente.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * Configuración de tópicos de Kafka.
 *
 * Define los tópicos necesarios para el sistema de eventos.
 */
@Configuration
public class KafkaConfig {

    @Value("${kafka.topic.cliente-creado}")
    private String clienteCreadoTopic;

    @Value("${kafka.topic.cliente-actualizado}")
    private String clienteActualizadoTopic;

    @Value("${kafka.topic.cliente-dlq}")
    private String clienteDlqTopic;

    /**
     * Tópico para eventos de cliente creado.
     */
    @Bean
    public NewTopic clienteCreadoTopic() {
        return TopicBuilder.name(clienteCreadoTopic)
                .partitions(3)
                .replicas(1)
                .config("retention.ms", "604800000") // 7 días
                . build();
    }

    /**
     * Tópico para eventos de cliente actualizado.
     */
    @Bean
    public NewTopic clienteActualizadoTopic() {
        return TopicBuilder.name(clienteActualizadoTopic)
                .partitions(3)
                .replicas(1)
                .config("retention. ms", "604800000") // 7 días
                .build();
    }

    /**
     * Dead Letter Queue para mensajes fallidos.
     */
    @Bean
    public NewTopic clienteDlqTopic() {
        return TopicBuilder.name(clienteDlqTopic)
                .partitions(1)
                .replicas(1)
                .config("retention. ms", "2592000000") // 30 días
                .build();
    }
}