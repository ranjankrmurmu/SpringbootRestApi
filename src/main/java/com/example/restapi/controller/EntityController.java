package com.example.restapi.controller;


import com.example.restapi.entity.UserModel;
import org.springframework.web.bind.annotation.*;
import com.example.restapi.entity.UserModel;

import java.util.*;

import java.util.HashMap;

@RestController
@RequestMapping("/user")
public class EntityController {

    private Map<Long,UserModel> userentries= new HashMap<>();

    @GetMapping
    public List<UserModel> getAll(){
        return new ArrayList<>(userentries.values());
    }


    @PostMapping
    public boolean createuser(@RequestBody UserModel user){
        userentries.put(user.getId(), user);
        return true;
    }
    @GetMapping("/hello")
    public String sayhello(){
        return "hi ranjan how are you ?";
    }
}
