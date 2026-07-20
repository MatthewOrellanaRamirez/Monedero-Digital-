package com.monedero.digital.dao;

import com.monedero.digital.model.User;

public interface UserDao {
    User saveUser(User user);
    User findByEmail(String email);
}