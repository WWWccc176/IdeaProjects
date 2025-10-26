//
package com.example.demo.controller;

import com.example.demo.dao.Userinf;
import com.example.demo.server.Userinfservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Userinf")
public class Userinfcontroller {
    @Autowired
    private Userinfservice userinfservice;

    // 增加
    @PostMapping("/add")
    public Boolean add(@RequestBody Userinf userinf) {
        // 假设Userinf实体类没有createTime字段或者已在其他地方处理
        return userinfservice.save(userinf);
    }

    // 删除
    @GetMapping("/delete/{id}")
    public Boolean delete(@PathVariable String id) {
        return userinfservice.removeById(id);
    }

    // 修改
    @PostMapping("/update")
    public Boolean update(@RequestBody Userinf userinf) {
        return userinfservice.updateById(userinf);
    }

    // 查询一个
    @GetMapping("/get/{id}")
    public Userinf get(@PathVariable String id) {
        return userinfservice.getById(id);
    }

    // 查询全部
    @GetMapping("/list")
    public List<Userinf> list() {
        return userinfservice.list();
    }
}

