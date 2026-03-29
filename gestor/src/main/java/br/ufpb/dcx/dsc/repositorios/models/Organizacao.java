package br.ufpb.dcx.dsc.repositorios.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Organizacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long org_id;

    private String nome;

    // O lado "mappedBy" indica que o mapeamento já foi feito na classe User
    @ManyToMany(mappedBy = "organizacoes")
    @JsonIgnore
    private List<User> users;

    // Uma organização tem muitos repositórios
    @OneToMany(mappedBy = "organizacao", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Repositorio> repositorios;

    public Organizacao() {}

    // Getters e Setters
    public Long getOrg_id() { return org_id; }
    public void setOrg_id(Long org_id) { this.org_id = org_id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }
    public List<Repositorio> getRepositorios() { return repositorios; }
    public void setRepositorios(List<Repositorio> repositorios) { this.repositorios = repositorios; }

}