package br.edu.unespar.hotel.controller;

import java.util.List;

import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.service.QuartoService;
import br.edu.unespar.hotel.model.TipoTarifa;
import br.edu.unespar.hotel.service.PrecoService;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    private final QuartoService service;
    private final PrecoService precoService;

    public QuartoController(QuartoService service, PrecoService precoService) {
        this.service = service;
        this.precoService = precoService;
    }

    @GetMapping
    public List<Quarto> listar(@RequestParam(required = false) Tipo tipo) {
        if (tipo != null) {
            return service.buscarPorTipo(tipo);
        }

        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quarto> buscar(@PathVariable Long id) {
        Quarto quarto = service.buscarPorId(id);

        if (quarto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quarto);
    }

    @PostMapping
    public Quarto cadastrar(@RequestBody Quarto quarto) {
        return service.cadastrar(quarto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Quarto> atualizar(
            @PathVariable Long id,
            @RequestBody Quarto quarto) {

        Quarto atualizado = service.atualizar(id, quarto);

        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        boolean removido = service.remover(id);

        if (!removido) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tipo")
    public List<Quarto> buscarPorTipo(
            @RequestParam Tipo tipo) {

        return service
                .buscarPorTipo(tipo);
    }

    @GetMapping("/disponiveis")
    public List<Quarto> listarDisponiveis() {
        return service.listarDisponiveis();
    }

    @GetMapping("/consulta")
    public List<Quarto> consultar(
            @RequestParam(required = false) Tipo tipo,
            @RequestParam(required = false) Double valorMaximo,
            @RequestParam(required = false) Disponibilidade disponibilidade) {

        return service.buscarComFiltros(tipo, valorMaximo, disponibilidade);
    }

    @GetMapping("/{id}/preco")
    public ResponseEntity<Double> calcularPreco(
            @PathVariable Long id,
            @RequestParam int dias,
            @RequestParam TipoTarifa tipoTarifa) {

        if (dias <= 0) {
            return ResponseEntity.badRequest().build();
        }

        Quarto quarto = service.buscarPorId(id);
        if (quarto == null) {
            return ResponseEntity.notFound().build();
        }

        double preco = precoService.calcular(
                quarto.getValorDiaria(), dias, tipoTarifa);

        return ResponseEntity.ok(preco);
    }
}
