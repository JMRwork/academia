package edu.infnet.academia.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AlunoRankingDTOResponse {
    private Long id;
    private String nome;
    private String email;
    private Long totalConclusoes;
}
