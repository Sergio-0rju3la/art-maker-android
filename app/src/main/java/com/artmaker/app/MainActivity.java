package com.artmaker.app;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.artmaker.app.api.ApiClient;
import com.artmaker.app.model.Obra;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "ArtMaker";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cargarObras();
    }

    private void cargarObras() {
        ApiClient.getObraApi().listarObras().enqueue(new Callback<List<Obra>>() {
            @Override
            public void onResponse(Call<List<Obra>> call, Response<List<Obra>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Obra> obras = response.body();
                    Log.d(TAG, "Obras recibidas: " + obras.size());
                    for (Obra o : obras) {
                        Log.d(TAG, o.getTitulo() + " - $" + o.getPrecio());
                    }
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