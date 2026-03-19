package com.centroweg.weg.avaliacao.infra.strategy.pagamento;

public class PagamentoDinheiro implements Pagamento{
    @Override
    public double processarPagamento(double valorBruto) {
        return 0;
    }
}
