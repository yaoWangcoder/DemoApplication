package com.wanno.demoapplication.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestLogin {

    @RequestMapping("/login")
    public String testLogin(){
        return "hello word!";
    }

    @RequestMapping("/test2")
    public String test2() {
        return "test2";
    }

}
