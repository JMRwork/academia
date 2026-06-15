package edu.infnet.academia.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import edu.infnet.academia.models.Aluno;
import edu.infnet.academia.models.AlunoRanking;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    List<Aluno> findByAtivoTrue();

    @Query("SELECT a.id AS id, a.nome AS nome, a.email AS email, COUNT(at) AS totalConclusoes " +
            "FROM Aluno a " +
            "LEFT JOIN a.alunoTreinos at WITH at.concluido = true " +
            "GROUP BY a.id, a.nome, a.email " +
            "ORDER BY totalConclusoes DESC")
    List<AlunoRanking> findRankingConclusoes();
}
