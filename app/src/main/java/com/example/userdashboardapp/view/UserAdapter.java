package com.example.userdashboardapp.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.userdashboardapp.R;
import com.example.userdashboardapp.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<User> userList = new ArrayList<>();

    public void setUserList(List<User> list) {
        if (list != null) {
            this.userList = list;
            notifyDataSetChanged();
        }
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView nameText, emailText, cityText;

        public UserViewHolder(View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.tvName);
            emailText = itemView.findViewById(R.id.tvEmail);
            cityText = itemView.findViewById(R.id.tvCity);
        }
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);

        holder.nameText.setText(user.getName() != null ? user.getName() : "N/A");
        holder.emailText.setText(user.getEmail() != null ? user.getEmail() : "N/A");

        if (user.getAddress() != null && user.getAddress().getCity() != null) {
            holder.cityText.setText(user.getAddress().getCity());
        } else {
            holder.cityText.setText("Unknown");
        }
    }

    @Override
    public int getItemCount() {
        return userList != null ? userList.size() : 0;
    }
}
