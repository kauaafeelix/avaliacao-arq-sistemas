package com.centroweg.weg.avaliacao.app.dto.venda;

import com.centroweg.weg.avaliacao.domain.model.Prato;
import com.centroweg.weg.avaliacao.domain.model.enums.TipoPagamento;

public record VendaResponseDto(

        Long id,
        Prato idPrato,
        Prato precoPrato,
        int quantidade,
        TipoPagamento tipoPagamento,
        double precoFinal
) {
}
