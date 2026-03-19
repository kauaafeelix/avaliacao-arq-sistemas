package com.centroweg.weg.avaliacao.app.dto.prato;

public record PratoResponseDto(
        Long id,
        String nome,
        double preco,
        int estoque
) {
}
