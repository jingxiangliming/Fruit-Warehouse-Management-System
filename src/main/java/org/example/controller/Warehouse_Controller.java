package org.example.controller;

import org.example.dto.ResultData;
import org.example.entity.Warehouse;
import org.example.service.User_type_Service;
import org.example.service.Warehouse_Service;
import org.example.utile.DateUitils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Warehouse")//地址映射
public class Warehouse_Controller extends BaseController<Warehouse>{
    @Autowired
    Warehouse_Service service;

    @Override
    public ResultData insert(Warehouse warehouse) throws Exception {
        warehouse.setStorageDate(DateUitils.getNowTime());
        return super.insert(warehouse);
    }
}