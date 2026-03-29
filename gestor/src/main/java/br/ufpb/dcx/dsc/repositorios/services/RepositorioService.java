package br.ufpb.dcx.dsc.repositorios.services; // Ajuste o pacote se necessário

import br.ufpb.dcx.dsc.repositorios.exceptions.RecursoNaoEncontradoException;
import br.ufpb.dcx.dsc.repositorios.models.Repositorio;
import br.ufpb.dcx.dsc.repositorios.repository.RepositorioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RepositorioService {

    @Autowired
    private RepositorioRepository repository;

    // Atualizei o parâmetro para Long (já que a PK agora é Long task_id)
    public Repositorio atualizar(Long taskId, Repositorio novoRepo) {
        Repositorio r = repository.findById(taskId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Repositório com ID " + taskId + " não foi encontrado."));

        r.setNome(novoRepo.getNome());
        r.setPrivate(novoRepo.isPrivate());
        // r.setOrganizacao(novoRepo.getOrganizacao());

        return repository.save(r);
    }

    public Repositorio salvar(Repositorio repo) {
        return repository.save(repo);
    }

    // Listar todos (Removi o filtro de idUsuario provisoriamente pois a estrutura de busca mudou)
    public List<Repositorio> listarTodos() {
        return repository.findAll();
    }

    // Atualizei para Long taskId
    // Usando exception nesse Método aqui
    public void deletar(Long taskId) {
        if (!repository.existsById(taskId)) {
            throw new RecursoNaoEncontradoException("Não é possível deletar. Repositório com ID " + taskId + " não encontrado.");
        }
        repository.deleteById(taskId);
    }
}