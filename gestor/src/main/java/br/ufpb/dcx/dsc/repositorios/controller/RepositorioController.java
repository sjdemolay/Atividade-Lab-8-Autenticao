package br.ufpb.dcx.dsc.repositorios.controller;

import br.ufpb.dcx.dsc.repositorios.dto.RepositorioDTO;
import br.ufpb.dcx.dsc.repositorios.models.Repositorio;
import br.ufpb.dcx.dsc.repositorios.services.RepositorioService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/repositorios")
public class RepositorioController {

    @Autowired
    private RepositorioService service;

    @Autowired
    private ModelMapper modelMapper;

    // Ação: Listar todos (sem o filtro antigo)
    @GetMapping
    public List<RepositorioDTO> listarTodos() {
        return service.listarTodos().stream()
                .map(repo -> modelMapper.map(repo, RepositorioDTO.class))
                .collect(Collectors.toList());
    }

    // Ação: Criar
    @PostMapping
    public RepositorioDTO criar(@Valid @RequestBody RepositorioDTO dto) {
        Repositorio repo = modelMapper.map(dto, Repositorio.class);
        return modelMapper.map(service.salvar(repo), RepositorioDTO.class);
    }

    // Ação: Atualizar (Agora recebe Long taskId)
    @PutMapping("/{taskId}")
    public RepositorioDTO atualizar(@PathVariable Long taskId, @Valid @RequestBody RepositorioDTO dto) {
        Repositorio repo = modelMapper.map(dto, Repositorio.class);
        Repositorio atualizado = service.atualizar(taskId, repo);
        return modelMapper.map(atualizado, RepositorioDTO.class);
    }

    // Ação: Deletar (Agora recebe Long taskId)
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deletar(@PathVariable Long taskId) {
        service.deletar(taskId);
        return ResponseEntity.noContent().build();
    }
}