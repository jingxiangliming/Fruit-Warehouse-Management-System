package org.example.service;

import org.example.dto.ResultData;
import org.example.entity.user;

import javax.servlet.http.HttpSession;


public interface User_Service extends BaseService<user>{
    ResultData login(user user, HttpSession session);

    ResultData updatepass(String pass, String pass1, String pass2, HttpSession session);
}
