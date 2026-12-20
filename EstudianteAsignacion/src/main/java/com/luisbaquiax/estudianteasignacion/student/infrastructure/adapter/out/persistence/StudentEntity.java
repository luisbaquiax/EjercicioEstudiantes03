package com.luisbaquiax.estudianteasignacion.student.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(nullable = false, unique = true)
    public String carne;
    @Column(nullable = false)
    public String nombre;
    @Column(nullable = false, unique = true)
    public String correo;
}
