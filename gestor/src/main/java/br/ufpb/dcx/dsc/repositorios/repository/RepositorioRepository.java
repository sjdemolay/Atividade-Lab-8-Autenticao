package br.ufpb.dcx.dsc.repositorios.repository;

import br.ufpb.dcx.dsc.repositorios.models.Repositorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositorioRepository extends JpaRepository<Repositorio, Long> {

    // Deixe vazio! Não coloque nenhuma query customizada por enquanto.
}