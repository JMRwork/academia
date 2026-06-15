package edu.infnet.academia.controllers;

import edu.infnet.academia.services.TreinoService;
import edu.infnet.academia.dtos.TreinoDTORequest;
import edu.infnet.academia.dtos.TreinoDTOResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    private final TreinoService treinoService;

    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    @PostMapping
    public ResponseEntity<TreinoDTOResponse> cadastrar(@RequestBody TreinoDTORequest request) {
        TreinoDTOResponse response = treinoService.criarTreino(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}