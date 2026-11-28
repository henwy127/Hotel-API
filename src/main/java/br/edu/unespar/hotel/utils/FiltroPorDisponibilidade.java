package br.edu.unespar.hotel.utils;

import java.util.function.Predicate;

import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;

public class FiltroPorDisponibilidade
        implements Predicate<Quarto>{

    @Override
    public boolean test(Quarto t) {
        if(t.getDisponibilidade() ==
                Disponibilidade.DISPONIVEL) {
            return true;
        }

        return false;
    }

}

