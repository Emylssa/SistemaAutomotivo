package br.com.sistemaautomotivo.service;

import br.com.sistemaautomotivo.dto.VeiculoRequest;
import br.com.sistemaautomotivo.entity.Modelo;
import br.com.sistemaautomotivo.entity.StatusVeiculo;
import br.com.sistemaautomotivo.entity.Veiculo;
import br.com.sistemaautomotivo.repository.ModeloRepository;
import br.com.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class VeiculoService {
    private final VeiculoRepository repository;
    private final ModeloRepository modeloRepository;
    public VeiculoService(VeiculoRepository repository, ModeloRepository modeloRepository) { this.repository = repository; this.modeloRepository = modeloRepository; }
    public List<Veiculo> listar() { return repository.findAll(); }
    public Veiculo buscar(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Veículo não encontrado")); }
    public Veiculo criar(VeiculoRequest request) { return salvar(new Veiculo(), request); }
    public Veiculo atualizar(Long id, VeiculoRequest request) { return salvar(buscar(id), request); }
    private Veiculo salvar(Veiculo v, VeiculoRequest r) {
        Modelo modelo = modeloRepository.findById(r.modeloId()).orElseThrow(() -> new RuntimeException("Modelo não encontrado"));
        v.setModelo(modelo); v.setAno(r.ano()); v.setCor(r.cor().trim()); v.setPreco(r.preco()); v.setQuilometragem(r.quilometragem()); v.setStatus(r.status());
        return repository.save(v);
    }
    public void excluir(Long id) { repository.delete(buscar(id)); }
    public List<Veiculo> filtrar(Long marcaId, Long modeloId, BigDecimal precoMax, Integer ano, StatusVeiculo status) {
        Specification<Veiculo> spec = (root, query, cb) -> cb.conjunction();
        if (marcaId != null) spec = spec.and((root,q,cb) -> cb.equal(root.get("modelo").get("marca").get("id"), marcaId));
        if (modeloId != null) spec = spec.and((root,q,cb) -> cb.equal(root.get("modelo").get("id"), modeloId));
        if (precoMax != null) spec = spec.and((root,q,cb) -> cb.lessThanOrEqualTo(root.get("preco"), precoMax));
        if (ano != null) spec = spec.and((root,q,cb) -> cb.equal(root.get("ano"), ano));
        if (status != null) spec = spec.and((root,q,cb) -> cb.equal(root.get("status"), status));
        return repository.findAll(spec);
    }
}
