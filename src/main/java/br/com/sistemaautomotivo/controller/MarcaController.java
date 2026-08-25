package br.com.sistemaautomotivo.controller;

import br.com.sistemaautomotivo.dto.MarcaRequest;
import br.com.sistemaautomotivo.entity.Marca;
import br.com.sistemaautomotivo.service.MarcaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/marcas")
@CrossOrigin
public class MarcaController {
    private final MarcaService service;
    public MarcaController(MarcaService service) { this.service = service; }
    @GetMapping public List<Marca> listar() { return service.listar(); }
    @GetMapping("/{id}") public Marca buscar(@PathVariable Long id) { return service.buscar(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Marca criar(@Valid @RequestBody MarcaRequest request) { return service.criar(request); }
    @PutMapping("/{id}") public Marca atualizar(@PathVariable Long id, @Valid @RequestBody MarcaRequest request) { return service.atualizar(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { service.excluir(id); }
}
