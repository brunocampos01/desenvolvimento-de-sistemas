package com.example.william.trabalho;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

/** Shows one cinema on the map. Open it with {@link #intentPara(Context, Cinema)}. */
public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {

    private static final String EXTRA_NOME = "nome";
    private static final String EXTRA_LOCALIZACAO = "localizacao";
    private static final String EXTRA_LATITUDE = "latitude";
    private static final String EXTRA_LONGITUDE = "longitude";
    private static final float ZOOM_RUA = 16f;

    public static Intent intentPara(Context context, Cinema cinema) {
        return new Intent(context, MapActivity.class)
                .putExtra(EXTRA_NOME, cinema.getNome())
                .putExtra(EXTRA_LOCALIZACAO, cinema.getLocalizacao())
                .putExtra(EXTRA_LATITUDE, cinema.getLatitude())
                .putExtra(EXTRA_LONGITUDE, cinema.getLongitude());
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);
        setTitle(getIntent().getStringExtra(EXTRA_NOME));

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        Intent intent = getIntent();
        LatLng posicao = new LatLng(
                intent.getDoubleExtra(EXTRA_LATITUDE, 0),
                intent.getDoubleExtra(EXTRA_LONGITUDE, 0));

        googleMap.addMarker(new MarkerOptions()
                .position(posicao)
                .title(intent.getStringExtra(EXTRA_NOME))
                .snippet(intent.getStringExtra(EXTRA_LOCALIZACAO)));
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(posicao, ZOOM_RUA));
    }
}
