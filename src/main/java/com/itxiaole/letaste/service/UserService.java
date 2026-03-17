package com.itxiaole.letaste.service;

import com.itxiaole.letaste.pojo.User;
import com.itxiaole.letaste.pojo.dto.UserDTO;

import java.util.List;

public interface UserService {

    void register(UserDTO userDTO);

    User login(UserDTO userDTO);
}
