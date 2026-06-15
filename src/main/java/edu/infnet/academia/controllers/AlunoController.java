package edu.infnet.academia.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.infnet.academia.dtos.AlunoDTORequest;
import edu.infnet.academia.dtos.AlunoDTOResponse;
import edu.infnet.academia.dtos.AlunoRankingDTOResponse;
import edu.infnet.academia.services.AlunoService;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<AlunoDTOResponse> cadastrar(@RequestBody AlunoDTORequest request) {
        AlunoDTOResponse response = alunoService.criarAluno(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<AlunoDTOResponse>> listarAtivos() {
        List<AlunoDTOResponse> ativos = alunoService.listarAtivos();
        return ResponseEntity.ok(ativos);
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<AlunoRankingDTOResponse>> ranking() {
        List<AlunoRankingDTOResponse> ranking = alunoService.getRankingConclusoes();
        return ResponseEntity.ok(ranking);
    }

}
