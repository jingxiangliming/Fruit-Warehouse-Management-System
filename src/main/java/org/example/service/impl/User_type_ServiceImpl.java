package org.example.service.impl;

import org.example.entity.type;
import org.example.mapper.user_mapper;
import org.example.mapper.user_type_mapper;
import org.example.service.User_type_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class User_type_ServiceImpl extends BaseServiceImpl<type> implements User_type_Service {
    @Autowired
    user_type_mapper mapper;
}
