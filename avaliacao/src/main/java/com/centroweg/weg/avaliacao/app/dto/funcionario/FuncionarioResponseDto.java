package com.centroweg.weg.avaliacao.app.dto.funcionario;

public record FuncionarioResponseDto(
        Long id,
        String nome,
        String cargo,
        double salario
) {

}
