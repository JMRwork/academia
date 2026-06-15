package edu.infnet.academia.models;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "avaliacoes_fisicas")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AvaliacaoFisica {

    @Id
    private String id;

    private Long alunoId;
    private Double peso;
    private Double altura;
    private Double percentualGordura;
    private String anotacoesMedicas;
}
