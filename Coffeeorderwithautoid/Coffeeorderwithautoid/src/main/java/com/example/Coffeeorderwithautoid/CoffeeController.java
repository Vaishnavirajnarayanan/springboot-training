package com.example.Coffeeorderwithautoid;

import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/coffee")
public class CoffeeController {
    private final CoffeeService service;
    public CoffeeController(CoffeeService service) {
        this.service = service;
    }
    @PostMapping
    public CoffeeModel addCoffee(@RequestBody CoffeeModel coffee) {
        return service.addCoffee(coffee);
    }
    @GetMapping
    public List<CoffeeModel> getOrders() {
        return service.getOrders();
    }
}