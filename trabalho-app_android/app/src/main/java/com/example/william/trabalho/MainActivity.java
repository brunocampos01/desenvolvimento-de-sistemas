package com.example.william.trabalho;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

/** Lists the cinemas; tapping one opens its location on the map. */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout listaCinemas = findViewById(R.id.lista_cinemas);
        for (Cinema cinema : Cinema.todos()) {
            Button botao = new Button(this);
            botao.setText(getString(R.string.cinema_item, cinema.getNome(), cinema.getLocalizacao()));
            botao.setOnClickListener(v -> startActivity(MapActivity.intentPara(this, cinema)));
            listaCinemas.addView(botao);
        }

        Button favoritos = findViewById(R.id.botao_favoritos);
        favoritos.setOnClickListener(v -> startActivity(new Intent(this, FavoritosActivity.class)));
    }
}
