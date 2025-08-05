package com.example.register.activity.services;

import com.example.register.activity.data.remote.models.request.LoginRequest;
import com.example.register.activity.data.remote.models.request.RegisterRequest;
import com.example.register.activity.data.remote.models.response.LoginResponse;
import com.example.register.activity.data.remote.models.response.RegisterResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("api/login") // ← Make sure your endpoint is correct
    Call<LoginResponse> loginUser(@Body LoginRequest request);
    @POST("api/register")  // Change to your actual API endpoint
    Call<RegisterResponse> registerUser(@Body RegisterRequest request);

}
