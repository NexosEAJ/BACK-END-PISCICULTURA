package br.com.zettasync.Main.controller;

import br.com.zettasync.Main.dto.SemanaControleDTO;
import br.com.zettasync.Main.service.SemanaControleService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SemanaControleController {

    private final SemanaControleService service;

    public SemanaControleController(SemanaControleService service) {
        this.service = service;
    }

    @GetMapping("/semanas/atual")
    public SemanaControleDTO semanaAtual() {
        try {
            return service.obterOuCriarSemanaAtual();
        } catch (DataIntegrityViolationException e) {
            // Outra requisição criou a semana ao mesmo tempo (constraint unique em dataInicio).
            // A transação anterior já foi desfeita, então a nova tentativa encontra a semana criada.
            return service.obterOuCriarSemanaAtual();
        }
    }
}