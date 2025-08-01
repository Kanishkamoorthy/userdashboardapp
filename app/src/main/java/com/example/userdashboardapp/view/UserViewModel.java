
package com.example.userdashboardapp.view;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.userdashboardapp.model.User;
import com.example.userdashboardapp.network.ApiService;
import com.example.userdashboardapp.network.RetrofitClient;
import com.example.userdashboardapp.repository.UserRepository;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserViewModel extends ViewModel {

    private final MutableLiveData<List<User>> userList = new MutableLiveData<>();
    private final UserRepository userRepository;

    public UserViewModel() {
        ApiService apiService = RetrofitClient.getApiService();
        userRepository = new UserRepository(apiService);
        loadUsers(); // initiate the API call
    }

    public LiveData<List<User>> getUserList() {
        return userList;
    }

    private void loadUsers() {
        userRepository.getUsers().enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    userList.postValue(response.body());
                } else {
                    userList.postValue(null); // API error
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                userList.postValue(null); // Network error
            }
        });
    }
}
