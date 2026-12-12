package com.artmaker.app;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.artmaker.app.adapter.ObraAdapter;
import com.artmaker.app.api.ApiClient;
import com.artmaker.app.model.Obra;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "ArtMaker";
    private RecyclerView listaObras;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listaObras = findViewById(R.id.listaObras);
        listaObras.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.botonIrPublicar).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, PublicarObraActivity.class)));
    }
    @Override
    protected void onResume() {
        super.onResume();
        cargarObras(); // se ejecuta cada vez que la pantalla vuelve a verse
    }

    private void cargarObras() {
        ApiClient.getObraApi().listarObras().enqueue(new Callback<List<Obra>>() {
            @Override
            public void onResponse(Call<List<Obra>> call, Response<List<Obra>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listaObras.setAdapter(new ObraAdapter(response.body()));
                } else {
                    Log.e(TAG, "El servidor respondió con error: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Obra>> call, Throwable t) {
                Log.e(TAG, "No se pudo conectar: " + t.getMessage());
                Toast.makeText(MainActivity.this,
                        "No se pudo conectar con la API", Toast.LENGTH_LONG).show();
            }
        });
    }
}