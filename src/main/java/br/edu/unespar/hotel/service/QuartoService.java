package br.edu.unespar.hotel.service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import br.edu.unespar.hotel.model.*;

@Service
public class QuartoService {

    private final List<Quarto> quartos = new ArrayList<>();

    private long proximoId = 1;

    public QuartoService() {

        quartos.add(new Quarto(
                proximoId++,
                103,
                180.0,
                Tipo.SIMPLES
        ));

        quartos.add(new Quarto(
                proximoId++,
                104,
                250.0,
                Tipo.DUPLO
        ));

        quartos.add(new Quarto(
                proximoId++,
                201,
                450.0,
                Tipo.COBERTURA
        ));

        quartos.add(new Quarto(
                proximoId++,
                202,
                500.0,
                Tipo.COBERTURA
        ));
    }

    public Quarto buscarPorId(
            Long id) {

        return quartos.stream()
                .filter(
                        q ->
                q.getId()
                        .equals(id)
        )
        .findFirst()
                .orElse(null);
   }

    public List<Quarto> listar() {

        return quartos;
    }

    public Quarto adicionar(
            Quarto quarto) {

        quarto.setId(
                proximoId++
        );

        quartos.add(
                quarto
        );

        return quarto;
   }

    public Quarto cadastrar(Quarto quarto) {

        quarto.setId(proximoId++);

        quartos.add(quarto);

        return quarto;
    }

    public Quarto atualizar(
            Long id,
            Quarto novosDados) {

        Quarto quarto =
                buscarPorId(id);

        if (quarto == null) {

            return null;
    }

        quarto.setNumero(
                novosDados.getNumero()
        );

        quarto.setValorDiaria(
                novosDados
                        .getValorDiaria()
        );

        quarto.setTipo(
                novosDados.getTipo()
        );

        return quarto;
    }

    public boolean remover(
            Long id) {

        return quartos.removeIf(
                q ->
                q.getId()
                        .equals(id)
    );
   }

    public List<Quarto> buscarPorTipo(
            Tipo tipo) {

        return quartos.stream()
                .filter(
                        q ->
                q.getTipo()
                == tipo
        )
        .toList();
   }

    public List<Quarto> listarDisponiveis() {
        return quartos.stream()
                .filter(q -> q.getDisponibilidade() == Disponibilidade.DISPONIVEL)
                .toList();
    }

    public List<Quarto> buscarComFiltros(
            Tipo tipo,
            Double valorMaximo,
            Disponibilidade disponibilidade) {

        Predicate<Quarto> filtro = quarto -> true;

        if (tipo != null) {
            filtro = filtro.and(quarto -> quarto.getTipo() == tipo);
        }

        if (valorMaximo != null) {
            filtro = filtro.and(
                    quarto -> quarto.getValorDiaria() <= valorMaximo
            );
        }

        if (disponibilidade != null) {
            filtro = filtro.and(
                    quarto -> quarto.getDisponibilidade() == disponibilidade
            );
        }

        return quartos.stream()
                .filter(filtro)
                .toList();
    }
}