package com.monedero.digital.service.isp;

import com.monedero.digital.model.User;

public interface ReadableUser {
    User getUserById(Long id);
    User getUserByEmail(String email);
}