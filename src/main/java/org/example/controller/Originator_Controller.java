package org.example.controller;


import org.example.entity.Originator;
import org.example.service.Originator_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Originator")//地址映射
public class Originator_Controller extends BaseController<Originator> {

    @Autowired
    Originator_Service service;
}