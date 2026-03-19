package com.centroweg.weg.avaliacao.app.mapper;

import com.centroweg.weg.avaliacao.app.dto.prato.PratoRequestDto;
import com.centroweg.weg.avaliacao.app.dto.prato.PratoResponseDto;
import com.centroweg.weg.avaliacao.domain.model.Prato;
import org.springframework.stereotype.Component;

@Component
public class PratoMapper {

    public Prato toEntity (PratoRequestDto request){

        return new Prato(
                request.nome(),
                request.preco(),
                request.estoque()
        );
    }

    public PratoResponseDto toDto (Prato prato){

        return new PratoResponseDto(
                prato.getId(),
                prato.getNome(),
                prato.getPreco(),
                prato.getEstoque()
        );
    }
}
