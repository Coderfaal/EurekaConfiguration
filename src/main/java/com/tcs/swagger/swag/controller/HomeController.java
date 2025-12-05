package com.tcs.swagger.swag.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public  String home(){
        return  "Hi swagggggggg";
    }
}
