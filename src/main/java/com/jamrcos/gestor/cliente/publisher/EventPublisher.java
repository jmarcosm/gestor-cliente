package com.jamrcos.gestor.cliente.publisher;

import com.jamrcos.gestor.cliente.event.ClienteActualizadoEvent;
import com.jamrcos.gestor.cliente.event.ClienteCreadoEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * Servicio para publicar eventos en Kafka.
 *
 * Actúa como productor de eventos para el sistema event-driven.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${kafka.topic.cliente-creado}")
    private String clienteCreadoTopic;

    @Value("${kafka.topic.cliente-actualizado}")
    private String clienteActualizadoTopic;

    /**
     * Publica un evento de cliente creado.
     *
     * @param event Evento con los datos del cliente creado
     */
    public void publishClienteCreadoEvent(ClienteCreadoEvent event) {
        log.info("Publicando evento ClienteCreado para cliente ID: {}", event.getClienteId());

        CompletableFuture<SendResult<String, Object>> future =
                kafkaTemplate.send(clienteCreadoTopic, event.getClienteId().toString(), event);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("Evento ClienteCreado publicado exitosamente. Offset: {}, Partition: {}",
                        result.getRecordMetadata().offset(),
                        result.getRecordMetadata().partition());
            } else {
                log.error("Error al publicar evento ClienteCreado para cliente ID: {}",
                        event.getClienteId(), ex);
            }
        });
    }

    /**
     * Publica un evento de cliente actualizado.
     *
     * @param event Evento con los datos del cliente actualizado
     */
    public void publishClienteActualizadoEvent(ClienteActualizadoEvent event) {
        log.info("Publicando evento ClienteActualizado para cliente ID: {}", event.getClienteId());

        CompletableFuture<SendResult<String, Object>> future =
                kafkaTemplate.send(clienteActualizadoTopic, event.getClienteId().toString(), event);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("Evento ClienteActualizado publicado exitosamente. Offset: {}, Partition: {}",
                        result.getRecordMetadata().offset(),
                        result.getRecordMetadata().partition());
            } else {
                log.error("Error al publicar evento ClienteActualizado para cliente ID: {}",
                        event.getClienteId(), ex);
            }
        });
    }
}