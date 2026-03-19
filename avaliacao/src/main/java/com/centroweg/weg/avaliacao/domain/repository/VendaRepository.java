package com.centroweg.weg.avaliacao.domain.repository;

import com.centroweg.weg.avaliacao.domain.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository<Venda, Long> {
}
