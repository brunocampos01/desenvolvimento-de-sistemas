package com.example.william.trabalho;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Filme {

    private String titulo;
    private String diretor;
    private String elenco;
    private int poster;
    private String sinopse;
    private String duracao;
    private String horarios;
    private String linguagem;
    private String trailer;
    private boolean favorito;

    public Filme(String titulo, boolean favorito) {
        this.titulo = titulo;
        this.favorito = favorito;
    }

    /** Sample data until the app loads real movies. */
    public static List<Filme> exemplos() {
        return Arrays.asList(
                new Filme("Filme 1", true),
                new Filme("Filme 2", false),
                new Filme("Filme 3", true),
                new Filme("Filme 4", true)
        );
    }

    public static List<Filme> favoritos(List<Filme> filmes) {
        List<Filme> favoritos = new ArrayList<>();
        for (Filme filme : filmes) {
            if (filme.isFavorito()) {
                favoritos.add(filme);
            }
        }
        return favoritos;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }

    public String getHorarios() {
        return horarios;
    }

    public void setHorarios(String horarios) {
        this.horarios = horarios;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getElenco() {
        return elenco;
    }

    public void setElenco(String elenco) {
        this.elenco = elenco;
    }

    public int getPoster() {
        return poster;
    }

    public void setPoster(int poster) {
        this.poster = poster;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public String getLinguagem() {
        return linguagem;
    }

    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }

    public String getTrailer() {
        return trailer;
    }

    public void setTrailer(String trailer) {
        this.trailer = trailer;
    }
}
