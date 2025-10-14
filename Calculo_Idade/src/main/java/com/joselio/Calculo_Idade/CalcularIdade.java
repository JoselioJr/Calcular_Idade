package com.joselio.Calculo_Idade;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalcularIdade {
    @GetMapping("/idade")
    public Pessoa calcularIdade(
            @RequestParam String nome,
            @RequestParam(required = false) String sobrenome,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataNascimento
    ) {
        LocalDate hoje = LocalDate.now();
        Period periodo = Period.between(dataNascimento, hoje);

        String nomeCompleto = nome + (sobrenome != null ? " " + sobrenome : "");

        return new Pessoa(nomeCompleto, periodo.getYears(), periodo.getMonths(), periodo.getDays());
    }
}
