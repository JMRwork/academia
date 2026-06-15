package edu.infnet.academia.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TreinoDTOResponse {
    private String nomeTreino;
    private String focoPrincipal;
    private String nomeInstrutor;
}
