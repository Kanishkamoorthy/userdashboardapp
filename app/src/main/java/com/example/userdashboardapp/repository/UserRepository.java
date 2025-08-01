package com.example.userdashboardapp.repository;

import com.example.userdashboardapp.model.User;
import com.example.userdashboardapp.network.ApiService;
import retrofit2.Call;
import java.util.List;

public class UserRepository {

    private final ApiService apiService;

    public UserRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public Call<List<User>> getUsers() {
        return apiService.getUsers();
    }
}
