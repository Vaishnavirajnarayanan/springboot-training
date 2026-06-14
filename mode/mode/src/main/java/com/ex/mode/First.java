package com.ex.mode;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class First {
    @GetMapping("/hi")
    public String display(){
        return "hi";
    }
    @GetMapping("/hi/{name}")
    public String display1(@PathVariable String name){
        return "hi" +name;
    }

}

