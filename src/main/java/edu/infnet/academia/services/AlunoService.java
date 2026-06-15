package edu.infnet.academia.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.infnet.academia.dtos.AlunoDTORequest;
import edu.infnet.academia.dtos.AlunoDTOResponse;
import edu.infnet.academia.dtos.AlunoRankingDTOResponse;
import edu.infnet.academia.models.Aluno;
import edu.infnet.academia.models.AlunoRanking;
import edu.infnet.academia.models.Plano;
import edu.infnet.academia.repositories.AlunoRepository;
import edu.infnet.academia.repositories.PlanoRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;

    public AlunoService(AlunoRepository alunoRepository, PlanoRepository planoRepository) {
        this.alunoRepository = alunoRepository;
        this.planoRepository = planoRepository;
    }

    @Transactional
    public AlunoDTOResponse criarAluno(AlunoDTORequest request) {
        Plano plano = planoRepository.findById(request.getPlanoId())
                .orElseThrow(() -> new RuntimeException("Plano não encontrado"));

        Aluno aluno = new Aluno();
        aluno.setNome(request.getNome());
        aluno.setEmail(request.getEmail());
        aluno.setDataNascimento(request.getDataNascimento());
        aluno.setPlano(plano);
        aluno.setAtivo(true); // por padrão, ativo

        Aluno salvo = alunoRepository.save(aluno);
        return toResponse(salvo);
    }

    public List<AlunoDTOResponse> listarAtivos() {
        return alunoRepository.findByAtivoTrue()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private AlunoDTOResponse toResponse(Aluno aluno) {
        return new AlunoDTOResponse(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail(),
                aluno.getDataNascimento(),
                aluno.getAtivo(),
                aluno.getPlano().getNome());
    }

    public List<AlunoRankingDTOResponse> getRankingConclusoes() {
        List<AlunoRanking> projections = alunoRepository.findRankingConclusoes();
        return projections.stream()
                .map(p -> new AlunoRankingDTOResponse(
                        p.getId(),
                        p.getNome(),
                        p.getEmail(),
                        p.getTotalConclusoes()))
                .collect(Collectors.toList());
    }
}
