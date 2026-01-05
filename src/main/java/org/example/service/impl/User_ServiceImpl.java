package org.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.example.dto.ResultData;
import org.example.entity.user;
import org.example.mapper.user_mapper;
import org.example.service.User_Service;
import org.example.utile.Md5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.List;

@Service
public class User_ServiceImpl extends BaseServiceImpl<user> implements User_Service {

    @Autowired
    user_mapper mapper;

    @Override
    public ResultData login(user user, HttpSession session) {
        List<user> u=mapper.selectList(new QueryWrapper<user>().eq("name",user.getName()));
        String pass= Md5Utils.getMD5(user.getPass(),32);
        session.setAttribute("user",u.get(0));
        session.setMaxInactiveInterval(600);
        System.out.println(u.get(0));
        if(u.size()!=1) return new ResultData(-1,"用户名非法!!!");
        if(u.get(0).getStatus()!=0) return new ResultData(-2,"用户状态错误！！");
        if(!u.get(0).getPass().equals(pass)) return new ResultData(-3,"密码错误！！！");
        return new ResultData(1);
    }

    @Override
    public ResultData updatepass(String pass, String pass1, String pass2, HttpSession session) {
       user u=(user) session.getAttribute("user");
       if(!pass1.equals(pass2)) return new ResultData(-1,"两次新密码不同");
       pass=Md5Utils.getMD5(pass,32);
       if(!u.getPass().equals(pass)) return new ResultData(-2,"原密码错误");
       pass1=Md5Utils.getMD5(pass1,32);
       u.setPass(pass1);
       mapper.update(null,new UpdateWrapper<user>()
               .eq("id",u.getId()).set("pass",pass1));  
       return new ResultData(1,"密码修改成功，再次登陆实现");
    }
}
