package com.demo.first.app.service;

import com.demo.first.app.UserController;
import com.demo.first.app.exceptions.UserNotFoundException;
import com.demo.first.app.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer, User> userDb=new HashMap<>();
    private final Logger logger = LoggerFactory.getLogger(UserController.class);
    public List<User> getAllUsers() {
        return new ArrayList<>(userDb.values());
    }

    public User createUser(User user){
        System.out.println(user.getEmail());
        userDb.putIfAbsent(user.getId(),user);
        return user;
    }

    public User updateUser(User user) {
        if(!userDb.containsKey(user.getId()))
            throw new UserNotFoundException("User with ID : "+user.getId()+" does not exist");

        userDb.put(user.getId(),user);
        return user;
    }

    public boolean deleteUser(int id) {
        if(!userDb.containsKey(id)){
            throw new UserNotFoundException("User with ID : "+id+" does not exist");

        }
        userDb.remove(id);
        return true;
    }

    public User getUserById(int id) {
        return userDb.get(id);
    }
}
