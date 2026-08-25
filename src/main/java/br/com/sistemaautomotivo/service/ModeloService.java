package br.com.sistemaautomotivo.service;

import br.com.sistemaautomotivo.dto.ModeloRequest;
import br.com.sistemaautomotivo.entity.Marca;
import br.com.sistemaautomotivo.entity.Modelo;
import br.com.sistemaautomotivo.repository.MarcaRepository;
import br.com.sistemaautomotivo.repository.ModeloRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ModeloService {
    private final ModeloRepository repository;
    private final MarcaRepository marcaRepository;
    public ModeloService(ModeloRepository repository, MarcaRepository marcaRepository) { this.repository = repository; this.marcaRepository = marcaRepository; }
    public List<Modelo> listar(Long marcaId) { return marcaId == null ? repository.findAll() : repository.findByMarcaId(marcaId); }
    public Modelo buscar(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Modelo não encontrado")); }
    public Modelo criar(ModeloRequest request) { return salvar(new Modelo(), request); }
    public Modelo atualizar(Long id, ModeloRequest request) { return salvar(buscar(id), request); }
    private Modelo salvar(Modelo modelo, ModeloRequest request) {
        Marca marca = marcaRepository.findById(request.marcaId()).orElseThrow(() -> new RuntimeException("Marca não encontrada"));
        modelo.setNome(request.nome().trim()); modelo.setMarca(marca); return repository.save(modelo);
    }
    public void excluir(Long id) { repository.delete(buscar(id)); }
}
