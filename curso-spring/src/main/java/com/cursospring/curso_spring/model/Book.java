package com.cursospring.curso_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// ? como trabajamos con lombok, aprovechamos el
@Data
// El AllargsConstructor es para crear un constructor con todos los atributos de la clase
@AllArgsConstructor
// El NoArgsConstructor es para crear un constructor sin atributos
@NoArgsConstructor
public class Book {
    private Long idBook;
    private String title;


}
