package com.centroweg.weg.avaliacao.app.dto.prato;

public record PratoRequestDto(
        String nome,
        double preco,
        int estoque
) {
}
