package org.example.controller;

import org.example.dto.ResultData;
import org.example.entity.Purchase;
import org.example.entity.Warehouse;
import org.example.service.Purchase_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("Purchase")
public class Purchase_Controller extends BaseController<Purchase> {

    @Autowired
    Purchase_Service service;

    @RequestMapping("insert")
    public ResultData insert(Purchase t)throws Exception{
        t.setTotalPrice(t.getUnitPrice()*t.getWeight());
        service.insert(t);
        return new ResultData(1);
    }
    @RequestMapping("update")
    public ResultData update(Purchase t)throws Exception{
        t.setTotalPrice(t.getUnitPrice()*t.getWeight());
        service.update(t);
        return new ResultData(1);
    }
}
