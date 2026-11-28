package br.edu.unespar.hotel.service.preco;

import org.springframework.stereotype.Component;

@Component
public class PrecoPromocional implements EstrategiaPreco {
    @Override
    public double calcular(double valorDiaria, int dias) {
        return valorDiaria * dias * 0.9; // 10% de desconto
    }
}