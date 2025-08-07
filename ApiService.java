package com.example.app;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("doctor_login.php") // Make sure this matches your API endpoint
    Call<ApiResponse> loginDoctor(@Body DoctorLoginData loginRequest);
}
