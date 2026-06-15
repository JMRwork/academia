package edu.infnet.academia.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.infnet.academia.dtos.AvaliacaoFisicaRequest;
import edu.infnet.academia.dtos.AvaliacaoFisicaResponse;
import edu.infnet.academia.services.AvaliacaoFisicaService;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService service;

    public AvaliacaoFisicaController(AvaliacaoFisicaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AvaliacaoFisicaResponse> cadastrar(@RequestBody AvaliacaoFisicaRequest request) {
        AvaliacaoFisicaResponse response = service.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/aluno/{alunoId}")
    public ResponseEntity<List<AvaliacaoFisicaResponse>> listarPorAluno(@PathVariable Long alunoId) {
        List<AvaliacaoFisicaResponse> avaliacoes = service.listarPorAluno(alunoId);
        return ResponseEntity.ok(avaliacoes);
    }
}
