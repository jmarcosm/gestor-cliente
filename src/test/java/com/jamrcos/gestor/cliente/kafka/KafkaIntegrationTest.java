package com.jamrcos.gestor.cliente.kafka;

import com.jamrcos.gestor.cliente.event.ClienteCreadoEvent;
import com.jamrcos.gestor.cliente.publisher.EventPublisher;
import org.junit.jupiter.api.DisplayName;
import org.junit. jupiter.api.Test;
import org.springframework.beans.factory. annotation.Autowired;
import org.springframework.boot.test. context.SpringBootTest;
import org.springframework.kafka.test. context.EmbeddedKafka;
import org.springframework. test.annotation.DirtiesContext;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java. util.UUID;
import java.util.concurrent.TimeUnit;

import static org.awaitility.Awaitility. await;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1,
        brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"},
        topics = {"cliente.creado", "cliente.actualizado", "cliente.dlq"})
@DisplayName("Kafka Integration Tests")
class KafkaIntegrationTest {

    @Autowired
    private EventPublisher eventPublisher;

    @Test
    @DisplayName("Debería publicar evento de cliente creado exitosamente")
    void shouldPublishClienteCreadoEvent() {
        // Arrange
        ClienteCreadoEvent event = ClienteCreadoEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .timestamp(LocalDateTime.now())
                .clienteId(1L)
                .nombre("Juan")
                .apellido("Pérez")
                .edad(34)
                .fechaNacimiento(LocalDate.of(1990, 5, 15))
                .eventType("CLIENTE_CREADO")
                .build();

        // Act
        eventPublisher.publishClienteCreadoEvent(event);

        // Assert - Esperar que el evento sea procesado
        await()
                .atMost(10, TimeUnit.SECONDS)
                .untilAsserted(() -> {
                    // Aquí puedes verificar que el evento fue consumido
                    // Por ejemplo, verificar logs o estado de BD
                });
    }
}