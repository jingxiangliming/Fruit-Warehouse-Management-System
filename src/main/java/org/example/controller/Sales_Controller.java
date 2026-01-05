package org.example.controller;

import org.example.dto.ResultData;
import org.example.entity.Purchase;
import org.example.entity.Sales;
import org.example.service.Purchase_Service;
import org.example.service.Sales_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("Sales")
public class Sales_Controller extends BaseController<Sales> {

    @Autowired
    Sales_Service service;

    @RequestMapping("insert")
    public ResultData insert(Sales t)throws Exception{
        t.setTotal_price(t.getUnit_price()*t.getWeight());
        service.insert(t);
        return new ResultData(1);
    }
    @RequestMapping("update")
    public ResultData update(Sales t)throws Exception{
        t.setTotal_price(t.getUnit_price()*t.getWeight());
        service.update(t);
        return new ResultData(1);
    }
}
