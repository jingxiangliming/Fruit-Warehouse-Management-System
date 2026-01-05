package org.example.controller;

import org.example.entity.fruit;
import org.example.entity.type;
import org.example.service.User_type_Service;
import org.example.service.fruit_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fruit")//地址映射
public class fruit_Controller extends BaseController<fruit>{

    @Autowired
    fruit_Service service;

}
