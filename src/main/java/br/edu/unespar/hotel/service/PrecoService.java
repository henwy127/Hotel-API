package br.edu.unespar.hotel.service;

import br.edu.unespar.hotel.model.TipoTarifa;
import br.edu.unespar.hotel.service.preco.EstrategiaPreco;
import br.edu.unespar.hotel.service.preco.PrecoNormal;
import br.edu.unespar.hotel.service.preco.PrecoPromocional;
import org.springframework.stereotype.Service;

@Service
public class PrecoService {
    private final PrecoNormal normal;
    private final PrecoPromocional promocional;

    public PrecoService(PrecoNormal normal, PrecoPromocional promocional) {
        this.normal = normal;
        this.promocional = promocional;
    }

    public double calcular(double valorDiaria, int dias, TipoTarifa tipoTarifa) {
        EstrategiaPreco estrategia = switch (tipoTarifa) {
            case NORMAL -> normal;
            case PROMOCIONAL -> promocional;
        };

        return estrategia.calcular(valorDiaria, dias);
    }
}
