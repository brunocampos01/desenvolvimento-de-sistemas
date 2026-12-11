package com.example.william.trabalho;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/** Shows the titles of the favorite movies. */
public class FavoritosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.favoritos);

        StringBuilder titulos = new StringBuilder();
        for (Filme filme : Filme.favoritos(Filme.exemplos())) {
            titulos.append(filme.getTitulo()).append('\n');
        }

        TextView lista = findViewById(R.id.lista_favoritos);
        lista.setText(titulos.toString().trim());
    }
}
