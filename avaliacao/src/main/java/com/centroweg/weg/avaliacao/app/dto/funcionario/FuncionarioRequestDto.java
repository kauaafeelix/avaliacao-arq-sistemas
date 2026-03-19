package com.centroweg.weg.avaliacao.app.dto.funcionario;

public record FuncionarioRequestDto(
        String nome,
        String cargo,
        double salario
) {
}
