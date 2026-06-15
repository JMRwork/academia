package edu.infnet.academia.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ValidacaoTokenResponse {
    private boolean valido;
    private Long alunoId;
}