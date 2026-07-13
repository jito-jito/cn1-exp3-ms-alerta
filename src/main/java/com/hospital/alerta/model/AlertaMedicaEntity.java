package com.hospital.alerta.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ALERTAS_MEDICAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertaMedicaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ID_PACIENTE", nullable = false)
    private String idPaciente;

    @Column(name = "TIPO_ANOMALIA", nullable = false)
    private String tipoAnomalia;

    @Column(name = "DESCRIPCION", nullable = false)
    private String descripcion;

    @Column(name = "VALOR_REGISTRADO")
    private double valorRegistrado;

    @Column(name = "FECHA_HORA")
    private String timestamp;
}
