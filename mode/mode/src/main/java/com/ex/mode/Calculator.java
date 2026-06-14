package com.ex.mode;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Calculator {
    @GetMapping("/calc/{a}/{b}")
    public String calc(@PathVariable int a, @PathVariable int b){
        StringBuilder sb=new StringBuilder();
        sb.append("Add:").append(a+b).append("\n");
        sb.append("Sub:").append(a-b).append("\n");
        sb.append("Mul:").append(a*b).append("\n");
        if(b!=0){
            sb.append("Quo:").append(a/b).append("\n");
            sb.append("Rem:").append(a%b).append("\n");
        }else{
            sb.append("Quo Division by zero not allowd\n");
            sb.append("Rem Division by zero not allowed\n");
        }
        return "<pre>" +sb.toString()+"</pre>";
    }

}
