package edu.infnet.academia.repositories;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import edu.infnet.academia.models.AvaliacaoFisica;

public interface AvaliacaoFisicaRepository extends MongoRepository<AvaliacaoFisica, String> {
    List<AvaliacaoFisica> findByAlunoId(Long alunoId);
}
