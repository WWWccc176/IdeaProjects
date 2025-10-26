package com.example.demo.Service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.infMapper.UMapper;
import com.example.demo.model.User;
import com.example.demo.Service.Server;
import org.springframework.stereotype.Service;

@Service
public class userimpl extends ServiceImpl<UMapper, User> implements Server {
}