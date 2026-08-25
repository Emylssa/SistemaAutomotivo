package br.com.sistemaautomotivo.service;

import br.com.sistemaautomotivo.dto.MarcaRequest;
import br.com.sistemaautomotivo.entity.Marca;
import br.com.sistemaautomotivo.repository.MarcaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarcaService {
    private final MarcaRepository repository;
    public MarcaService(MarcaRepository repository) { this.repository = repository; }
    public List<Marca> listar() { return repository.findAll(); }
    public Marca buscar(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Marca não encontrada")); }
    public Marca criar(MarcaRequest request) {
        if (repository.findByNomeIgnoreCase(request.nome()).isPresent()) throw new RuntimeException("Marca já cadastrada");
        return repository.save(new Marca(request.nome().trim()));
    }
    public Marca atualizar(Long id, MarcaRequest request) {
        Marca marca = buscar(id); marca.setNome(request.nome().trim()); return repository.save(marca);
    }
    public void excluir(Long id) { repository.delete(buscar(id)); }
}
