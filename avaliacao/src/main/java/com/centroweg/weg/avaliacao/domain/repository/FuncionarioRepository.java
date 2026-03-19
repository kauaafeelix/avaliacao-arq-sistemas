package com.centroweg.weg.avaliacao.domain.repository;

import com.centroweg.weg.avaliacao.domain.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {


}
