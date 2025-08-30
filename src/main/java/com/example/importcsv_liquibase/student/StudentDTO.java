package com.example.importcsv_liquibase.student;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StudentDTO {

    private Long id;

    private String uuid;

    private String name;

    private String surname;

    private LocalDateTime dateNaissance;

    private Integer taille;
}
