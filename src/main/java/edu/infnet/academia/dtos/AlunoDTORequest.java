package edu.infnet.academia.dtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class AlunoDTORequest {
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private Long planoId;

}
