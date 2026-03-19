package com.centroweg.weg.avaliacao.app.service;

import com.centroweg.weg.avaliacao.app.dto.funcionario.FuncionarioRequestDto;
import com.centroweg.weg.avaliacao.app.dto.funcionario.FuncionarioResponseDto;
import com.centroweg.weg.avaliacao.app.mapper.FuncionarioMapper;
import com.centroweg.weg.avaliacao.domain.model.Funcionario;
import com.centroweg.weg.avaliacao.domain.repository.FuncionarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class FuncionarioService {

    private final FuncionarioMapper mapper;
    private final FuncionarioRepository repository;

    public FuncionarioResponseDto cadastrarFuncionario(FuncionarioRequestDto request){

        Funcionario funcionario = mapper.toEntity(request);

        repository.save(funcionario);

        return mapper.toDto(funcionario);
    }


    public List<FuncionarioResponseDto> listarTodos(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public FuncionarioResponseDto buscarFuncionarioPorId (Long id){

        Funcionario funcionario = repository.findById(id).
                orElseThrow(()-> new RuntimeException("O funcionário não existe."));
        return mapper.toDto(funcionario);
    }

    public FuncionarioResponseDto atualizarFuncionario (Long id, FuncionarioRequestDto request){

        Funcionario funcionario = repository.findById(id).
                orElseThrow(()-> new RuntimeException("O funcionário não existe."));

        funcionario.setNome(request.nome());
        funcionario.setCargo(request.cargo());
        funcionario.setSalario(request.salario());

        repository.save(funcionario);

        return mapper.toDto(funcionario);
    }

    public void demitirFuncionario(Long id){

        Funcionario funcionario = repository.findById(id).
                orElseThrow(()-> new RuntimeException("O funcionário não existe."));

        repository.deleteById(id);
    }
}
