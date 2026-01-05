package org.example.service.impl;

import org.example.entity.Purchase;
import org.example.mapper.Purchase_mapper;
import org.example.mapper.user_mapper;
import org.example.service.Purchase_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Purchase_ServiceImpl extends BaseServiceImpl<Purchase> implements Purchase_Service {
    @Autowired
    Purchase_mapper mapper;
}
