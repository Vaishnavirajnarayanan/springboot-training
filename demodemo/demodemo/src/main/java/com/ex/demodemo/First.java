package com.ex.demodemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class First {
    @GetMapping("/hello")
    public String sayHello(){
        return "hellooooooooooooooooooooooooooooo";
    }
    @GetMapping("/name")
    public String sayHell(){
        return "Vaishnavi";
    }
    @GetMapping("/address")
    public String sayHel(){
        return "Tirupur";
    }
    @GetMapping("/color")
    public String sayHe(){
        return "black";
    }
}
