package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.Service.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Qualifier("server")
    @Autowired
    private Server Server;

    //增加
    @PostMapping("/add")
    public Boolean add(@RequestBody User user) {
        user.setCreateTime(LocalDateTime.now());
        return Server.save(user);
    }

    //删除
    @GetMapping("delete/{id}")
    public Boolean delete(@PathVariable Integer id) {
        return Server.removeById(id);
    }

    //修改
    @PostMapping("/update")
    public Boolean update(@RequestBody User user) {
        return Server.updateById(user);
    }

    //查询
    @GetMapping("/get/{id}")
    public User get(@PathVariable Integer id) {
        return Server.getById(id);
    }

    //查询全部
    @GetMapping("/list")
    public List<User> list() {
        return Server.list();
    }

}