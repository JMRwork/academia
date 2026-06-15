package edu.infnet.academia.dtos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AlunoDTOResponse {
    private Long id;
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private Boolean ativo;
    private String nomePlano;
}
