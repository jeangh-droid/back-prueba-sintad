package com.tecnica.prueba.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String apellido;

    @Column(unique = true)
    private String correo;

    @Column(unique = true)
    private String telefono;

    private LocalDate fechaRegistro;

    @Column(nullable = false)
    private Boolean estado;

    @PrePersist
    private void fechaRegistroDefault() {
        if (this.fechaRegistro == null)
            this.fechaRegistro = LocalDate.now();
    }
}
