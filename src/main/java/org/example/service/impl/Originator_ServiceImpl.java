package org.example.service.impl;

import org.example.entity.Originator;
import org.example.mapper.Originator_mapper;
import org.example.mapper.user_mapper;
import org.example.service.Originator_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Originator_ServiceImpl extends BaseServiceImpl<Originator> implements Originator_Service {
    @Autowired
    Originator_mapper mapper;
}
