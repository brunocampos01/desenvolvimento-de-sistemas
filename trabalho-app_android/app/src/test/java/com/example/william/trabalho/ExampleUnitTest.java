package com.example.william.trabalho;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

/** Local unit tests that run on the development machine (no device needed). */
public class ExampleUnitTest {

    @Test
    public void listsTheThreeCinemas() {
        assertEquals(3, Cinema.todos().size());
    }

    @Test
    public void everyCinemaIsInFlorianopolis() {
        for (Cinema cinema : Cinema.todos()) {
            assertFalse(cinema.getNome().isEmpty());
            assertTrue(cinema.getNome(), cinema.getLatitude() > -27.9 && cinema.getLatitude() < -27.3);
            assertTrue(cinema.getNome(), cinema.getLongitude() > -48.7 && cinema.getLongitude() < -48.3);
        }
    }

    @Test
    public void favoritosKeepsOnlyFavoriteMovies() {
        List<Filme> filmes = Arrays.asList(new Filme("A", true), new Filme("B", false), new Filme("C", true));

        List<Filme> favoritos = Filme.favoritos(filmes);

        assertEquals(2, favoritos.size());
        assertEquals("A", favoritos.get(0).getTitulo());
        assertEquals("C", favoritos.get(1).getTitulo());
    }
}
