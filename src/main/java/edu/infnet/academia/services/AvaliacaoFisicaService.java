package edu.infnet.academia.services;

import org.springframework.stereotype.Service;

import edu.infnet.academia.dtos.AvaliacaoFisicaRequest;
import edu.infnet.academia.dtos.AvaliacaoFisicaResponse;
import edu.infnet.academia.models.AvaliacaoFisica;
import edu.infnet.academia.repositories.AvaliacaoFisicaRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AvaliacaoFisicaService {

    private final AvaliacaoFisicaRepository repository;

    public AvaliacaoFisicaService(AvaliacaoFisicaRepository repository) {
        this.repository = repository;
    }

    public AvaliacaoFisicaResponse cadastrar(AvaliacaoFisicaRequest request) {
        AvaliacaoFisica avaliacao = new AvaliacaoFisica();
        avaliacao.setAlunoId(request.getAlunoId());
        avaliacao.setPeso(request.getPeso());
        avaliacao.setAltura(request.getAltura());
        avaliacao.setPercentualGordura(request.getPercentualGordura());
        avaliacao.setAnotacoesMedicas(request.getAnotacoesMedicas());

        AvaliacaoFisica salva = repository.save(avaliacao);
        return toResponse(salva);
    }

    public List<AvaliacaoFisicaResponse> listarPorAluno(Long alunoId) {
        return repository.findByAlunoId(alunoId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private AvaliacaoFisicaResponse toResponse(AvaliacaoFisica avaliacao) {
        return new AvaliacaoFisicaResponse(
                avaliacao.getId(),
                avaliacao.getAlunoId(),
                avaliacao.getPeso(),
                avaliacao.getAltura(),
                avaliacao.getPercentualGordura(),
                avaliacao.getAnotacoesMedicas());
    }
}