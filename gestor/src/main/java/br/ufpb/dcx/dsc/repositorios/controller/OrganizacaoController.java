package br.ufpb.dcx.dsc.repositorios.controller;

import br.ufpb.dcx.dsc.repositorios.models.Organizacao;
import br.ufpb.dcx.dsc.repositorios.services.OrganizacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizacoes")
public class OrganizacaoController {

    @Autowired
    private OrganizacaoService service;

    @GetMapping
    public List<Organizacao> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public Organizacao criar(@RequestBody Organizacao org) {
        return service.criar(org);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Organizacao> atualizar(@PathVariable Long id, @RequestBody Organizacao org) {
        return service.atualizar(id, org)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        return service.remover(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}