package br.edu.unespar.hotel.controller;

import java.util.List;

import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.service.QuartoService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    private final QuartoService service;

    public QuartoController(QuartoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Quarto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Quarto buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Quarto cadastrar(@RequestBody Quarto quarto) {
        return service.cadastrar(quarto);
    }

    @PutMapping("/{id}")
    public Quarto atualizar(
            @PathVariable Long id,
            @RequestBody Quarto quarto) {

        return service.atualizar(
                id,
                quarto
        );
    }

    @DeleteMapping("/{id}")
    public void remover(
            @PathVariable Long id) {

        service.remover(id);
  }

    @GetMapping("/tipo")
    public List<Quarto> buscarPorTipo(
            @RequestParam Tipo tipo) {

        return service
                .buscarPorTipo(tipo);
   }
}