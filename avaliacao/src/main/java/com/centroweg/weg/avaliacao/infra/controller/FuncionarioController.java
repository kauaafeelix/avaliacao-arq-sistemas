package com.centroweg.weg.avaliacao.infra.controller;

import com.centroweg.weg.avaliacao.app.dto.funcionario.FuncionarioRequestDto;
import com.centroweg.weg.avaliacao.app.dto.funcionario.FuncionarioResponseDto;
import com.centroweg.weg.avaliacao.app.service.FuncionarioService;
import com.centroweg.weg.avaliacao.domain.model.Funcionario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioService service;


    @PostMapping
    public ResponseEntity<FuncionarioResponseDto> save (@RequestBody FuncionarioRequestDto request){

        FuncionarioResponseDto response = service.cadastrarFuncionario(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDto>> findAll(){

        List<FuncionarioResponseDto> response = service.listarTodos();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDto> findById(@PathVariable Long id){
        FuncionarioResponseDto response = service.buscarFuncionarioPorId(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDto> update(
            @PathVariable Long id,
            @RequestBody FuncionarioRequestDto request
            ){

        FuncionarioResponseDto response = service.atualizarFuncionario(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        service.demitirFuncionario(id);
        return ResponseEntity.noContent().build();
    }


}
