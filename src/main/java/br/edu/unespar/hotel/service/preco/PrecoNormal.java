package br.edu.unespar.hotel.service.preco;

import org.springframework.stereotype.Component;

@Component
public class PrecoNormal implements EstrategiaPreco {
    @Override
    public double calcular(double valorDiaria, int dias) {
        return valorDiaria * dias;
    }
}
