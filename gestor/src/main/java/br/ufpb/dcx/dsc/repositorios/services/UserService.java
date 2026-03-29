package br.ufpb.dcx.dsc.repositorios.services;

import br.ufpb.dcx.dsc.repositorios.models.User;
import br.ufpb.dcx.dsc.repositorios.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    // Criar
    public User criar(User user) {
        return repository.save(user);
    }

    // Atualizar
    public Optional<User> atualizar(Long id, User userAtualizado) {
        return repository.findById(id).map(u -> {
            u.setNome(userAtualizado.getNome());
            u.setEmail(userAtualizado.getEmail());
            // Como é OneToOne com cascade, atualizar a foto aqui já reflete no banco
            u.setPhoto(userAtualizado.getPhoto());
            return repository.save(u);
        });
    }

    // Remover
    public boolean remover(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}