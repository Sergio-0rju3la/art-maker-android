package com.artmaker.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.artmaker.app.api.ApiClient;
import com.artmaker.app.model.NuevaObra;
import com.artmaker.app.model.RespuestaApi;
import com.artmaker.app.util.ValidadorObra;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PublicarObraActivity extends AppCompatActivity {

    private EditText campoTitulo, campoImagen, campoDescripcion, campoPrecio, campoIdGaleria;
    private RadioButton rbAgotado;
    private Button botonPublicar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_publicar_obra);

        campoTitulo = findViewById(R.id.campoTitulo);
        campoImagen = findViewById(R.id.campoImagen);
        campoDescripcion = findViewById(R.id.campoDescripcion);
        campoPrecio = findViewById(R.id.campoPrecio);
        campoIdGaleria = findViewById(R.id.campoIdGaleria);
        rbAgotado = findViewById(R.id.rbAgotado);
        botonPublicar = findViewById(R.id.botonPublicar);

        botonPublicar.setOnClickListener(v -> publicarObra());
    }

    private void publicarObra() {
        String titulo = campoTitulo.getText().toString();
        String precioTexto = campoPrecio.getText().toString();
        String idGaleriaTexto = campoIdGaleria.getText().toString();

        // 1. Validar antes de enviar
        List<String> errores = ValidadorObra.validar(titulo, precioTexto, idGaleriaTexto);
        if (!errores.isEmpty()) {
            Toast.makeText(this, errores.get(0), Toast.LENGTH_LONG).show();
            return;
        }

        // 2. Armar el objeto a enviar
        int estado = rbAgotado.isChecked() ? 1 : 0;
        NuevaObra obra = new NuevaObra(
                titulo.trim(),
                campoImagen.getText().toString().trim(),
                campoDescripcion.getText().toString().trim(),
                Double.parseDouble(precioTexto.trim().replace(',', '.')),
                estado,
                Integer.parseInt(idGaleriaTexto.trim()));

        // 3. Enviar el POST
        botonPublicar.setEnabled(false); // evita enviar dos veces
        ApiClient.getObraApi().crearObra(obra).enqueue(new Callback<RespuestaApi>() {
            @Override
            public void onResponse(Call<RespuestaApi> call, Response<RespuestaApi> response) {
                botonPublicar.setEnabled(true);
                if (response.isSuccessful()) {
                    Toast.makeText(PublicarObraActivity.this,
                            "Obra publicada correctamente", Toast.LENGTH_SHORT).show();
                    finish(); // cierra esta pantalla y vuelve a la galería
                } else {
                    Toast.makeText(PublicarObraActivity.this,
                            "No se pudo publicar (código " + response.code() + ")",
                            Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<RespuestaApi> call, Throwable t) {
                botonPublicar.setEnabled(true);
                Toast.makeText(PublicarObraActivity.this,
                        "No se pudo conectar con la API", Toast.LENGTH_LONG).show();
            }
        });
    }
}