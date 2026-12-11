package com.example.william.trabalho;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** A cinema in Florianópolis, with the coordinates shown on the map. */
public final class Cinema {

    // Approximate coordinates of each shopping mall.
    private static final List<Cinema> TODOS = Collections.unmodifiableList(Arrays.asList(
            new Cinema("Cinesystem", "Shopping Iguatemi", -27.5868, -48.5137),
            new Cinema("Cinemark", "Floripa Shopping", -27.5513, -48.4983),
            new Cinema("Cinespaço", "Beiramar Shopping", -27.5866, -48.5455)
    ));

    private final String nome;
    private final String localizacao;
    private final double latitude;
    private final double longitude;

    public Cinema(String nome, String localizacao, double latitude, double longitude) {
        this.nome = nome;
        this.localizacao = localizacao;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public static List<Cinema> todos() {
        return TODOS;
    }

    public String getNome() {
        return nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}
