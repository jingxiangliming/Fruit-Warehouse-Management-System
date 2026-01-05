package org.example.controller;

import org.apache.ibatis.annotations.Insert;
import org.example.dto.ResultData;
import org.example.entity.user;
import org.example.service.User_Service;
import org.example.utile.DateUitils;
import org.example.utile.Md5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@RestController
@RequestMapping("/User")//地址映射
public class user_controller extends BaseController<user>{
    @Autowired
    User_Service service;

    @Override
    public ResultData insert(user user) throws Exception {
        user.setCreatedate(DateUitils.getNowTime());
        user.setPass(Md5Utils.getMD5("123",32));
        return super.insert(user);
    }

    @RequestMapping("/login")
    public ResultData loogin(user user, HttpSession session){
        return service.login(user,session);
    }

    @RequestMapping("/outlogin")
    public void outlogin(HttpSession session, HttpServletResponse resp) throws IOException {
        session.removeAttribute("user");
        resp.sendRedirect("login.html");
    }
    @RequestMapping("/self")
    public Object self(HttpSession session){
        return session.getAttribute("user");
    }
    @RequestMapping("/updatepass")
    public ResultData updatepass(String pass, String pass1, String pass2, HttpSession session) {
        return service.updatepass(pass, pass1, pass2, session);
    }
}
