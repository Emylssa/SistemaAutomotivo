package br.com.sistemaautomotivo.repository;

import br.com.sistemaautomotivo.entity.StatusVeiculo;
import br.com.sistemaautomotivo.entity.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long>, JpaSpecificationExecutor<Veiculo> {}
