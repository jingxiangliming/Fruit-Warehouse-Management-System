package org.example.controller;

import org.example.entity.type;
import org.example.service.User_type_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/User_Type")//地址映射
public class User_Type_controller extends BaseController<type>{
    @Autowired
    User_type_Service service;

}
