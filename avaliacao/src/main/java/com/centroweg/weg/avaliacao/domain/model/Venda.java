package com.centroweg.weg.avaliacao.domain.model;

import com.centroweg.weg.avaliacao.domain.model.enums.TipoPagamento;
import com.centroweg.weg.avaliacao.infra.strategy.pagamento.Pagamento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Prato idPrato;

    @Column(nullable = false)
    private Prato precoPrato;

    @Column(nullable = false)
    private int quantidade;

    @Enumerated(EnumType.STRING)
    private TipoPagamento tipoPagamento;

    @Column (nullable = false)
    private double precoFinal;

    public Venda(Prato idPrato, Prato precoPrato, int quantidade, TipoPagamento tipoPagamento, double precoFinal) {
        this.idPrato = idPrato;
        this.precoPrato = precoPrato;
        this.quantidade = quantidade;
        this.tipoPagamento = tipoPagamento;
        this.precoFinal = precoFinal;
    }
}
