package com.artmaker.app.api;

import com.artmaker.app.model.NuevaObra;
import com.artmaker.app.model.Obra;
import com.artmaker.app.model.RespuestaApi;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ObraApi {
    @GET("api/obras")
    Call<List<Obra>> listarObras();
    @POST("api/obras")
    Call<RespuestaApi> crearObra(@Body NuevaObra obra);
}