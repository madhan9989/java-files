package com.example.app;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface DoctorApi {
    @POST("doctor_login.php")
    Call<ApiResponse> loginDoctor(@Body DoctorLoginData loginData);
}
