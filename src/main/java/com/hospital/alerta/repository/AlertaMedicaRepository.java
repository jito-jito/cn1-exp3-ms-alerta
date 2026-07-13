package com.hospital.alerta.repository;

import com.hospital.alerta.model.AlertaMedicaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertaMedicaRepository extends JpaRepository<AlertaMedicaEntity, Long> {
    List<AlertaMedicaEntity> findByIdPaciente(String idPaciente);
}
