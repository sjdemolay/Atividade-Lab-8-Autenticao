package br.ufpb.dcx.dsc.repositorios.models;

import jakarta.persistence.*;

@Entity
public class Repositorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long task_id; // Conforme o diagrama

    private String nome;

    @Column(name = "isPrivate") // Garante o nome exato da coluna
    private boolean isPrivate;

    // Muitos repositórios pertencem a uma Organização
    @ManyToOne
    @JoinColumn(name = "org_id")
    private Organizacao organizacao;

    public Repositorio() {}

    // Getters e Setters
    public Long getTask_id() { return task_id; }
    public void setTask_id(Long task_id) { this.task_id = task_id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public boolean isPrivate() { return isPrivate; }
    public void setPrivate(boolean isPrivate) { this.isPrivate = isPrivate; }
    public Organizacao getOrganizacao() { return organizacao; }
    public void setOrganizacao(Organizacao organizacao) { this.organizacao = organizacao; }
}