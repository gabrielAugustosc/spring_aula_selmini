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
public class TestController {

    @GetMapping("saudacao")
    public Map<String, String> saudacao(@RequestParam(defaultValue = "Fiap") String nome) {
        return Map.of("mensagem", "Olá, " + nome);
    }

    @GetMapping("/somar")
    public  Map<String, Integer> somar (int a, int b){
        return Map.of("resultado", a + b);
    }

    @GetMapping("/dividir")
    public Map<String, Double> dividir (int a, int b) {
        if (b == 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Burro, não exite divisão por zero");
        }
        return Map.of("resultado", (double)a/b);
    }

}
