package com.hospital.alerta.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.alerta.model.AlertaMedicaEntity;
import com.hospital.alerta.repository.AlertaMedicaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AlertaConsumerServicio {

    @Autowired
    private AlertaMedicaRepository repository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "${app.kafka.topics.input:alertas}", groupId = "${spring.kafka.consumer.group-id:alerta-group}")
    public void consumirAlerta(String mensaje) {
        log.warn("Alerta recibida desde Kafka: {}", mensaje);
        try {
            AlertaMedicaEntity entity = objectMapper.readValue(mensaje, AlertaMedicaEntity.class);
            AlertaMedicaEntity guardada = repository.save(entity);
            log.info("Alerta guardada en base de datos Oracle con ID: {}", guardada.getId());
        } catch (JsonProcessingException e) {
            log.error("Error al procesar y guardar la alerta recibida: {}", mensaje, e);
        }
    }
}
