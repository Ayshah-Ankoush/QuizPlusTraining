package com.example.demo.services;

import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.example.demo.models.User;

@Service
public class UserService {

    private ArrayList<User> userList = new ArrayList<User>(Arrays.asList(
            new User("Tarek", "tarek123", "Tarek@gmail.com"),
            new User("Saleh", "saleh111", "s@hotmail.com")
    ));

    public ArrayList<User> getUserList() {
        return this.userList;
    }

    public boolean addUserToUserList(User user) {
        return userList.add(user);
    }

    public boolean deleteUser(String userName) {
        return userList.removeIf(user -> user.getUserName().equals(userName));
    }
}