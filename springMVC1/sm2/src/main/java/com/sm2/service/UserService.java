package com.sm2.service;


import com.sm2.pojo.Users;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<Users> getAllUsers();
}
