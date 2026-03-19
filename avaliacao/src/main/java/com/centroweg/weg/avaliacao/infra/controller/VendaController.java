package com.centroweg.weg.avaliacao.infra.controller;

import com.centroweg.weg.avaliacao.app.dto.venda.VendaRequestDto;
import com.centroweg.weg.avaliacao.app.dto.venda.VendaResponseDto;
import com.centroweg.weg.avaliacao.app.service.VendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService service;

    @PostMapping
    public ResponseEntity<VendaResponseDto> save (@RequestBody VendaRequestDto request){

        VendaResponseDto response = service.realizarVenda(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<VendaResponseDto>> findAll(){

        List<VendaResponseDto> response = service.listarTodasAsVendas();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VendaResponseDto> findById(@PathVariable Long id){
        VendaResponseDto response = service.buscarVendaPorId(id);

        return ResponseEntity.ok(response);
    }
}
