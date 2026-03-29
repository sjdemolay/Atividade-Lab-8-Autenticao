package br.ufpb.dcx.dsc.repositorios.config;

import br.ufpb.dcx.dsc.repositorios.models.User;
import br.ufpb.dcx.dsc.repositorios.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeedConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Verifica se o admin já existe para não duplicar toda vez que reiniciar
        if (userRepository.findByEmail("admin@admin.com").isEmpty()) {

            User admin = new User();
            admin.setNome("Administrador do Sistema");
            admin.setEmail("admin@admin.com");
            admin.setSenha(passwordEncoder.encode("123456"));

            userRepository.save(admin);

            System.out.println("✅ Seed Executado: Usuário Admin criado com sucesso!");
        }
    }
}