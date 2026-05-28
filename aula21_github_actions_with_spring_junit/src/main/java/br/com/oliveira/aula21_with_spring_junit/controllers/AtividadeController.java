package br.com.oliveira.aula21_with_spring_junit.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/atividade")
public class AtividadeController {

    @GetMapping("/nome")
    public String getNomeCompleto() {
        return "Érlon Viana dos Santos";
    }
}