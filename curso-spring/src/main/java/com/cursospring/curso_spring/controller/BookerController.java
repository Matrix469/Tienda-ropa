package com.cursospring.curso_spring.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/v1/booker")
public class BookerController {

    @GetMapping("/name")
    public String getName() {
        return "Game of Thrones";
    }

}