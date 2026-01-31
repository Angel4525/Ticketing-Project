package com.cydeo.service;

import com.cydeo.dto.UserDTO;

public interface KeycloakService {

    String getLoggedInUserName();

    void userCreate(UserDTO dto);

    void userUpdate(UserDTO userDTO);

    public void userDelete(String userName);

    }
