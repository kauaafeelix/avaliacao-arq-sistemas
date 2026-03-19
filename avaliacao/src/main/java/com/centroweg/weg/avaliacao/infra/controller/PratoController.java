package com.centroweg.weg.avaliacao.infra.controller;

import com.centroweg.weg.avaliacao.app.dto.prato.PratoRequestDto;
import com.centroweg.weg.avaliacao.app.dto.prato.PratoResponseDto;
import com.centroweg.weg.avaliacao.app.service.PratoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/pratos")
public class PratoController {

    private final PratoService service;


    @PostMapping
    public ResponseEntity<PratoResponseDto> save (@RequestBody PratoRequestDto request){

        PratoResponseDto response = service.cadastrarPrato(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PratoResponseDto>> findAll(){

        List<PratoResponseDto> response = service.listarTodos();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PratoResponseDto> findById(@PathVariable Long id){
        PratoResponseDto response = service.buscarPratoPorId(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PratoResponseDto> update(
            @PathVariable Long id,
            @RequestBody PratoRequestDto request
    ){

        PratoResponseDto response = service.atualizarPrato(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        service.deletarPrato(id);
        return ResponseEntity.noContent().build();
    }
}
