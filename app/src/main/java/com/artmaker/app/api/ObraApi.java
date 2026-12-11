package com.artmaker.app.api;

import com.artmaker.app.model.Obra;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ObraApi {
    @GET("api/obras")
    Call<List<Obra>> listarObras();
}