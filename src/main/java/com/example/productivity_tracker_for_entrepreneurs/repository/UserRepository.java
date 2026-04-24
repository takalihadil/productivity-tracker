package com.example.productivity_tracker_for_entrepreneurs.repository;
import com.example.productivity_tracker_for_entrepreneurs.model.User;
import java.util.*;
public class UserRepository {
    private List<User> users = new ArrayList<>();

    public User save(User u) {
        users.add(u);
        return u;
    }

    public List<User> findAll() {
        return users;
    }
}
