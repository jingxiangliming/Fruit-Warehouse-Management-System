package org.example.service.impl;

import org.example.entity.fruit;
import org.example.entity.type;
import org.example.mapper.fruit_mapper;
import org.example.mapper.user_mapper;
import org.example.service.User_type_Service;
import org.example.service.fruit_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class fruit_ServiceImpl extends BaseServiceImpl<fruit> implements fruit_Service {
    @Autowired
    fruit_mapper mapper;
}
