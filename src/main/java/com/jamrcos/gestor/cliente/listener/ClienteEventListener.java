package com.jamrcos.gestor.cliente.listener;

import com.jamrcos.gestor.cliente.event.ClienteActualizadoEvent;
import com.jamrcos.gestor.cliente.event.ClienteCreadoEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework. kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging. handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype. Component;

/**
 * Listener para consumir eventos de Kafka relacionados con clientes.
 *
 * Implementa procesos asincrónicos como:
 * - Envío de emails de bienvenida
 * - Auditoría de cambios
 * - Sincronización con otros sistemas
 * - Notificaciones push
 */
@Component
@Slf4j
public class ClienteEventListener {

    /**
     * Consume eventos de cliente creado.
     * Procesa tareas asíncronas como envío de email de bienvenida.
     */
    @KafkaListener(
            topics = "${kafka.topic.cliente-creado}",
            groupId = "${kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleClienteCreadoEvent(
            @Payload ClienteCreadoEvent event,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {

        log.info("Consumiendo evento ClienteCreado: ID={}, Nombre={} {}, Partition={}, Offset={}",
                event.getClienteId(),
                event.getNombre(),
                event.getApellido(),
                partition,
                offset);

        try {
            // Simular envío de email de bienvenida
            enviarEmailBienvenida(event);

            // Simular registro de auditoría
            registrarAuditoria(event);

            // Simular sincronización con CRM externo
            sincronizarConCRM(event);

            log.info("Evento ClienteCreado procesado exitosamente para cliente ID: {}",
                    event.getClienteId());

        } catch (Exception e) {
            log.error("Error procesando evento ClienteCreado para cliente ID: {}",
                    event.getClienteId(), e);
            // El evento será reintentado o enviado a DLQ según configuración
            throw e;
        }
    }

    /**
     * Consume eventos de cliente actualizado.
     */
    @KafkaListener(
            topics = "${kafka.topic.cliente-actualizado}",
            groupId = "${kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleClienteActualizadoEvent(
            @Payload ClienteActualizadoEvent event,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {

        log.info("Consumiendo evento ClienteActualizado: ID={}, Partition={}, Offset={}",
                event.getClienteId(), partition, offset);

        try {
            // Simular notificación de cambios
            notificarCambios(event);

            // Simular actualización en sistemas externos
            actualizarSistemasExternos(event);

            log.info("Evento ClienteActualizado procesado exitosamente para cliente ID:  {}",
                    event. getClienteId());

        } catch (Exception e) {
            log.error("Error procesando evento ClienteActualizado para cliente ID: {}",
                    event.getClienteId(), e);
            throw e;
        }
    }

    /**
     * Dead Letter Queue listener para mensajes fallidos.
     */
    @KafkaListener(
            topics = "${kafka.topic.cliente-dlq}",
            groupId = "${kafka.consumer.group-id}-dlq",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleDeadLetterQueue(
            @Payload Object event,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {

        log.error("Mensaje enviado a DLQ:  Partition={}, Offset={}, Payload={}",
                partition, offset, event);

        // Aquí puedes implementar lógica para:
        // - Alertar al equipo de operaciones
        // - Guardar en BD para análisis posterior
        // - Reintentar manualmente
    }

    // ========== Métodos Simulados de Procesos Asincrónicos ==========

    private void enviarEmailBienvenida(ClienteCreadoEvent event) {
        log.info("📧 Enviando email de bienvenida a:  {} {} (ID: {})",
                event. getNombre(), event.getApellido(), event.getClienteId());

        // Aquí iría la integración con servicio de email (SendGrid, AWS SES, etc.)
        // emailService.send(event. getEmail(), "Bienvenido", template);

        // Simular delay de procesamiento
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread. currentThread().interrupt();
        }
    }

    private void registrarAuditoria(ClienteCreadoEvent event) {
        log.info("📝 Registrando auditoría para cliente ID: {}", event. getClienteId());

        // Aquí iría la lógica para guardar en tabla de auditoría
        // auditService.log("CLIENTE_CREADO", event);
    }

    private void sincronizarConCRM(ClienteCreadoEvent event) {
        log.info("🔄 Sincronizando cliente ID: {} con CRM externo", event. getClienteId());

        // Aquí iría la integración con CRM (Salesforce, HubSpot, etc.)
        // crmClient.createContact(event);
    }

    private void notificarCambios(ClienteActualizadoEvent event) {
        log.info("🔔 Notificando cambios para cliente ID: {}", event.getClienteId());

        // Aquí iría la lógica de notificaciones push
        // notificationService.sendPush(event);
    }

    private void actualizarSistemasExternos(ClienteActualizadoEvent event) {
        log.info("🔄 Actualizando sistemas externos para cliente ID: {}", event. getClienteId());

        // Aquí iría la integración con sistemas legacy o APIs externas
        // externalSystemClient.updateCustomer(event);
    }
}