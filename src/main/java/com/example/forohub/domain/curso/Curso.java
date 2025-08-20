package com.example.forohub.domain.curso;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "Curso") // Nombre de la entidad JPA
@Table(name = "curso") // Nombre de la tabla en la base de datos a la que se va a mapear la entidad.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String categoria;
}
