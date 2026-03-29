package br.ufpb.dcx.dsc.repositorios.exceptions;

import java.time.LocalDateTime;
import java.util.List;

public class ErroResposta {
    private LocalDateTime timestamp;
    private Integer status;
    private String erro;
    private String mensagem;
    private String path;
    private List<String> errosDeValidacao;

    public ErroResposta(Integer status, String erro, String mensagem, String path) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.erro = erro;
        this.mensagem = mensagem;
        this.path = path;
    }

    // Getters e Setters
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public String getErro() { return erro; }
    public void setErro(String erro) { this.erro = erro; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public List<String> getErrosDeValidacao() { return errosDeValidacao; }
    public void setErrosDeValidacao(List<String> errosDeValidacao) { this.errosDeValidacao = errosDeValidacao; }
}