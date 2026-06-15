package edu.infnet.academia.dtos;

import lombok.Data;

@Data
public class TreinoDTORequest {
    private Long id;
    private String nomeTreino;
    private String focoPrincipal;
    private Long instrutorId;

}
