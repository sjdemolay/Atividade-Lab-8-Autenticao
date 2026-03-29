package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.repository.OrganizacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrganizacaoService {

    @Autowired
    private OrganizacaoRepository repository;

    public Organizacao criar(Organizacao org) {
        return repository.save(org);
    }

    public List<Organizacao> listarTodas() {
        return repository.findAll();
    }

    public Optional<Organizacao> atualizar(Long id, Organizacao orgAtualizada) {
        return repository.findById(id).map(o -> {
            o.setNome(orgAtualizada.getNome());
            return repository.save(o);
        });
    }

    public boolean remover(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}