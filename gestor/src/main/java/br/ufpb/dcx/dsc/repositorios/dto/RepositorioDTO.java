package br.ufpb.dcx.dsc.repositorios.dto;

import br.ufpb.dcx.dsc.repositorios.validation.PrefixoRepo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RepositorioDTO {

    private Long task_id;

    // Validação 1: Não pode ser nulo ou apenas espaços em branco
    @NotBlank(message = "O nome do repositório é obrigatório e não pode ficar em branco.")
    // Validação 2: Tamanho mínimo e máximo de caracteres
    @Size(min = 5, max = 100, message = "O nome do repositório deve ter entre 5 e 100 caracteres.")
    // Validação 3 (Customizada): A nossa anotação!
    @PrefixoRepo
    private String nome;

    // Outra validação padrão: O boolean não pode vir vazio no JSON
    @NotNull(message = "O status de privacidade (isPrivate) deve ser informado.")
    private Boolean isPrivate;

    // Getters e Setters
    public Long getTask_id() { return task_id; }
    public void setTask_id(Long task_id) { this.task_id = task_id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Boolean getIsPrivate() { return isPrivate; }
    public void setIsPrivate(Boolean isPrivate) { this.isPrivate = isPrivate; }
}