package com.example.importcsv_liquibase.student;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Table(name = "students", schema = "data")
@Entity
public class StudentDAO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String uuid;

    private String name;

    private String surname;

    @Column(name = "date_naissance")
    private LocalDateTime dateNaissance;

    private Integer taille;

}
