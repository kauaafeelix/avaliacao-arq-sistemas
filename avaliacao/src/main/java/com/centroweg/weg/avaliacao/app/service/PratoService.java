package com.centroweg.weg.avaliacao.app.service;

import com.centroweg.weg.avaliacao.app.dto.prato.PratoRequestDto;
import com.centroweg.weg.avaliacao.app.dto.prato.PratoResponseDto;
import com.centroweg.weg.avaliacao.app.mapper.PratoMapper;
import com.centroweg.weg.avaliacao.domain.model.Prato;
import com.centroweg.weg.avaliacao.domain.repository.PratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PratoService {

    private final PratoMapper mapper;
    private final PratoRepository repository;

    public PratoResponseDto cadastrarPrato(PratoRequestDto request){

        Prato prato = mapper.toEntity(request);

        repository.save(prato);

        return mapper.toDto(prato);
    }


    public List<PratoResponseDto> listarTodos(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public PratoResponseDto buscarPratoPorId (Long id){

        Prato prato = repository.findById(id).
                orElseThrow(()-> new RuntimeException("O prato não existe."));
        return mapper.toDto(prato);
    }

    public PratoResponseDto atualizarPrato (Long id, PratoRequestDto request){

        Prato prato = repository.findById(id).
                orElseThrow(()-> new RuntimeException("O prato não existe."));

        prato.setNome(request.nome());
        prato.setPreco(request.preco());
        prato.setEstoque(request.estoque());

        repository.save(prato);

        return mapper.toDto(prato);
    }

    public void deletarPrato(Long id){

        Prato prato = repository.findById(id).
                orElseThrow(()-> new RuntimeException("O prato não existe."));

        repository.deleteById(id);
    }

}
