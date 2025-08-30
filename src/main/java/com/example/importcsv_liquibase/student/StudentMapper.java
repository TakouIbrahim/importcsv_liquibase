package com.example.importcsv_liquibase.student;


import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {

     StudentDAO convertToDAO(StudentDTO studentDTO);

     StudentDTO convertToDTO(StudentDAO studentDAO);
}
