package edu.infnet.academia.services;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import edu.infnet.academia.dtos.TokenResponse;
import edu.infnet.academia.dtos.ValidacaoTokenResponse;
import edu.infnet.academia.repositories.AlunoRepository;

@Service
public class TokenService {

    private final RedisTemplate<String, String> redisTemplate;
    private final AlunoRepository repository;
    private static final long TTL = 5;

    public TokenService(RedisTemplate<String, String> redisTemplate, AlunoRepository repository) {
        this.redisTemplate = redisTemplate;
        this.repository = repository;
    }

    public TokenResponse gerarToken(Long usuarioId) {
        if (!repository.existsById(usuarioId)) {
            return new TokenResponse(null, "Usuário não encontrado");
        }
        String token = UUID.randomUUID().toString();
        redisTemplate.opsForValue().set(token, usuarioId.toString(), TTL, TimeUnit.MINUTES);
        return new TokenResponse(token, "Token gerado com sucesso por 5 minutos");
    }

    public ValidacaoTokenResponse validarToken(String token) {
        String alunoToken = redisTemplate.opsForValue().get(token);
        return new ValidacaoTokenResponse(alunoToken != null, alunoToken != null ? Long.valueOf(alunoToken) : null);
    }
}
