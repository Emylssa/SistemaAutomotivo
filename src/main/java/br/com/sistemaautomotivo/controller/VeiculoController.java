package br.com.sistemaautomotivo.controller;

import br.com.sistemaautomotivo.dto.VeiculoRequest;
import br.com.sistemaautomotivo.entity.StatusVeiculo;
import br.com.sistemaautomotivo.entity.Veiculo;
import br.com.sistemaautomotivo.service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin
public class VeiculoController {
    private final VeiculoService service;
    public VeiculoController(VeiculoService service) { this.service = service; }
    @GetMapping public List<Veiculo> listar() { return service.listar(); }
    @GetMapping("/{id}") public Veiculo buscar(@PathVariable Long id) { return service.buscar(id); }
    @GetMapping("/filtro") public List<Veiculo> filtrar(
            @RequestParam(required = false) Long marcaId,
            @RequestParam(required = false) Long modeloId,
            @RequestParam(required = false) BigDecimal precoMax,
            @RequestParam(required = false) Integer ano,
            @RequestParam(required = false) StatusVeiculo status) {
        return service.filtrar(marcaId, modeloId, precoMax, ano, status);
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Veiculo criar(@Valid @RequestBody VeiculoRequest request) { return service.criar(request); }
    @PutMapping("/{id}") public Veiculo atualizar(@PathVariable Long id, @Valid @RequestBody VeiculoRequest request) { return service.atualizar(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { service.excluir(id); }
}
