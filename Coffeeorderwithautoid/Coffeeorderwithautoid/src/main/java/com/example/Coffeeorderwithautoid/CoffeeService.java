package com.example.Coffeeorderwithautoid;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CoffeeService {
    private List<CoffeeModel> orders = new ArrayList<>();
    private int nextId = 1;

    public CoffeeModel addCoffee(CoffeeModel coffee) {
        coffee.setId(nextId++);
        orders.add(coffee);
        return coffee;
    }

    public List<CoffeeModel> getOrders() {
        return orders;
    }
}