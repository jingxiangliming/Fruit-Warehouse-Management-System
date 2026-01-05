package org.example.service.impl;

import org.example.entity.Sales;
import org.example.mapper.Sales_mapper;
import org.example.service.Sales_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Sales_ServiceImpl extends BaseServiceImpl<Sales> implements Sales_Service {
@Autowired
    Sales_mapper mapper;
}
