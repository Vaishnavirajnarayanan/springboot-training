package com.example.frontendbackend;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Jsonclass {
    @GetMapping("/addd/{a}/{b}")
    public Map<String,Object> addd(@PathVariable int a, @PathVariable int b){
        return Map.of("operation" ,"addition","result" ,a+b);
    }
}