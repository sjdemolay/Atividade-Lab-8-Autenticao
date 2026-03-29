package br.ufpb.dcx.dsc.repositorios.controller;

import br.ufpb.dcx.dsc.repositorios.dto.LoginDTO;
import br.ufpb.dcx.dsc.repositorios.dto.MudarSenhaDTO;
import br.ufpb.dcx.dsc.repositorios.models.User;
import br.ufpb.dcx.dsc.repositorios.repository.UserRepository;
import br.ufpb.dcx.dsc.repositorios.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Rota 1: Login (Retorna o Token JWT)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO dto) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getSenha());
        var auth = this.authenticationManager.authenticate(usernamePassword);

        // Se a senha bater, gera o token
        var token = tokenService.gerarToken((User) auth.getPrincipal());

        return ResponseEntity.ok(token);
    }

    // Rota 2: Mudar Senha
    @PostMapping("/mudar-senha")
    public ResponseEntity<String> mudarSenha(@RequestBody MudarSenhaDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // Criptografa a nova senha antes de salvar no banco
        user.setSenha(passwordEncoder.encode(dto.getNovaSenha()));
        userRepository.save(user);

        return ResponseEntity.ok("Senha alterada com sucesso!");
    }
}