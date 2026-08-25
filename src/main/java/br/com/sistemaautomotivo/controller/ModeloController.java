package br.com.sistemaautomotivo.controller;

import br.com.sistemaautomotivo.dto.ModeloRequest;
import br.com.sistemaautomotivo.entity.Modelo;
import br.com.sistemaautomotivo.service.ModeloService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/modelos")
@CrossOrigin
public class ModeloController {
    private final ModeloService service;
    public ModeloController(ModeloService service) { this.service = service; }
    @GetMapping public List<Modelo> listar(@RequestParam(required = false) Long marcaId) { return service.listar(marcaId); }
    @GetMapping("/{id}") public Modelo buscar(@PathVariable Long id) { return service.buscar(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Modelo criar(@Valid @RequestBody ModeloRequest request) { return service.criar(request); }
    @PutMapping("/{id}") public Modelo atualizar(@PathVariable Long id, @Valid @RequestBody ModeloRequest request) { return service.atualizar(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { service.excluir(id); }
}
