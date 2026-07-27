package com.example.demo.controllers;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.User;
import com.example.demo.services.UserService;

@RestController
public class UserController {

    @Autowired // بعمل instance منها بدون ما نستدعي ال class
    UserService service;

    @RequestMapping("/users")
    public ArrayList<User> getAllUsers() {
        return service.getUserList();
    }

    @RequestMapping(method = RequestMethod.POST, value = "/users")
    public boolean addUser(@RequestBody User user) {
        return service.addUserToUserList(user);
    }

    @RequestMapping(method = RequestMethod.DELETE, value = "/users/{userName}")
    public boolean deleteUser(@PathVariable String userName) {
        return service.deleteUser(userName);
    }
}