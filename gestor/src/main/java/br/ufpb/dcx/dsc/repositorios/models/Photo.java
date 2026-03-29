package br.ufpb.dcx.dsc.repositorios.models;

import jakarta.persistence.*;

@Entity
public class Photo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long photo_id;

    private String url;

    // Construtor vazio obrigatório do JPA
    public Photo() {}

    public Photo(String url) {
        this.url = url;
    }

    // Getters e Setters
    public Long getPhoto_id() { return photo_id; }
    public void setPhoto_id(Long photo_id) { this.photo_id = photo_id; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
}