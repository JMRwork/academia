package edu.infnet.academia.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.infnet.academia.dtos.TreinoDTORequest;
import edu.infnet.academia.dtos.TreinoDTOResponse;
import edu.infnet.academia.models.Instrutor;
import edu.infnet.academia.models.Treino;
import edu.infnet.academia.repositories.InstrutorRepository;
import edu.infnet.academia.repositories.TreinoRepository;

@Service
public class TreinoService {

    private final TreinoRepository treinoRepository;
    private final InstrutorRepository instrutorRepository;

    public TreinoService(TreinoRepository treinoRepository, InstrutorRepository instrutorRepository) {
        this.treinoRepository = treinoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    @Transactional
    public TreinoDTOResponse criarTreino(TreinoDTORequest request) {
        Instrutor instrutor = instrutorRepository.findById(request.getInstrutorId())
                .orElseThrow(() -> new RuntimeException("Instrutor não encontrado"));

        Treino treino = new Treino();
        treino.setNome(request.getNomeTreino());
        treino.setFoco(request.getFocoPrincipal());
        treino.setInstrutor(instrutor);

        Treino salvo = treinoRepository.save(treino);
        return toResponse(salvo);
    }

    private TreinoDTOResponse toResponse(Treino treino) {
        return new TreinoDTOResponse(
                treino.getNome(),
                treino.getFoco(),
                treino.getInstrutor().getNome());
    }
}