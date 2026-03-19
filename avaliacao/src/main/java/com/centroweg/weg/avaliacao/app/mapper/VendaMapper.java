package com.centroweg.weg.avaliacao.app.mapper;

import com.centroweg.weg.avaliacao.app.dto.venda.VendaRequestDto;
import com.centroweg.weg.avaliacao.app.dto.venda.VendaResponseDto;
import com.centroweg.weg.avaliacao.domain.model.Venda;
import org.springframework.stereotype.Component;

@Component
public class VendaMapper {

    public Venda toEntity (VendaRequestDto request){
        return new Venda(
                request.idPrato(),
                request.precoPrato(),
                request.quantidade(),
                request.tipoPagamento(),
                request.precoFinal()
        );

    }
    public VendaResponseDto toDto (Venda venda){
        return new VendaResponseDto(
                venda.getId(),
                venda.getIdPrato(),
                venda.getPrecoPrato(),
                venda.getQuantidade(),
                venda.getTipoPagamento(),
                venda.getPrecoFinal()
        );
    }
}
