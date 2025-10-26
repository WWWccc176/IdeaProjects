package com.example.demo.server.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.mapper.Userinfmapper;
import com.example.demo.dao.Userinf;
import com.example.demo.server.Userinfservice;
import org.springframework.stereotype.Service;

@Service
public class Userinfserviceimpl extends ServiceImpl<Userinfmapper, Userinf> implements Userinfservice {
}