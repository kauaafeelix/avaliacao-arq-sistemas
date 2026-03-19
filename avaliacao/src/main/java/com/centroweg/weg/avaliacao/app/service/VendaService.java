package com.centroweg.weg.avaliacao.app.service;

import com.centroweg.weg.avaliacao.app.dto.venda.VendaRequestDto;
import com.centroweg.weg.avaliacao.app.dto.venda.VendaResponseDto;
import com.centroweg.weg.avaliacao.app.mapper.VendaMapper;
import com.centroweg.weg.avaliacao.domain.model.Venda;
import com.centroweg.weg.avaliacao.domain.repository.VendaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VendaService {

    private final VendaMapper mapper;
    private final VendaRepository repository;

    public VendaResponseDto realizarVenda(VendaRequestDto request){

        Venda venda = mapper.toEntity(request);

        repository.save(venda);

        return mapper.toDto(venda);
    }


    public List<VendaResponseDto> listarTodasAsVendas(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public VendaResponseDto buscarVendaPorId (Long id){

        Venda venda = repository.findById(id).
                orElseThrow(()-> new RuntimeException("O venda não existe."));
        return mapper.toDto(venda);
    }

}
