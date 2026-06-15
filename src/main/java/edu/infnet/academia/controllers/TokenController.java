package edu.infnet.academia.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.infnet.academia.dtos.TokenResponse;
import edu.infnet.academia.dtos.ValidacaoTokenResponse;
import edu.infnet.academia.services.TokenService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/tokens")
public class TokenController {
    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @GetMapping("gerar/{id}")
    public ResponseEntity<TokenResponse> gerarToken(@PathVariable Long id) {
        TokenResponse tokenResponse = tokenService.gerarToken(id);
        return ResponseEntity.ok(tokenResponse);
    }

    @GetMapping("validar")
    public ResponseEntity<ValidacaoTokenResponse> validarToken(@RequestParam String token) {
        ValidacaoTokenResponse validacaoResponse = tokenService.validarToken(token);
        return ResponseEntity.ok(validacaoResponse);
    }
}
