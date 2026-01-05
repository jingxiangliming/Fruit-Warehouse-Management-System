package org.example.service.impl;

import org.example.entity.Warehouse;
import org.example.mapper.Warehouse_mapper;
import org.example.service.Warehouse_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Warehouse_ServiceImpl extends BaseServiceImpl<Warehouse> implements Warehouse_Service {
    @Autowired
    Warehouse_mapper mapper;
}
