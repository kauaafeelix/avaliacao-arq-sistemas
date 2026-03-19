package com.centroweg.weg.avaliacao.app.mapper;

import com.centroweg.weg.avaliacao.app.dto.funcionario.FuncionarioRequestDto;
import com.centroweg.weg.avaliacao.app.dto.funcionario.FuncionarioResponseDto;
import com.centroweg.weg.avaliacao.domain.model.Funcionario;
import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity (FuncionarioRequestDto request){
        return new Funcionario(
                request.nome(),
                request.cargo(),
                request.salario()
                );

    }

    public FuncionarioResponseDto toDto (Funcionario funcionario){

        return new FuncionarioResponseDto(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getCargo(),
                funcionario.getSalario()
        );
    }
}
