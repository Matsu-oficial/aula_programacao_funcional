package br.fiap.teste.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TesteController {

    @GetMapping("/saudacao")
    public Map<String, String> saudacao(@RequestParam(defaultValue = "Fiap") String nome) {
        return Map.of("saudacao", "Olá, " + nome);
    }

    @GetMapping("/dividir")
    public Map<String, Double> divisao(int num1, int num2) {
        if(num2 == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não é possível dividir por zero");
        }
        return Map.of("Resultado: ", (double)num1/num2);
    }

}
