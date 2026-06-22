package com.example.hellobackend;

import org.springframework.stereotype.Service;

@Service
public class Helloservice {
    public String printtable(int n) {
        String result = "";
        for(int i = 1; i <=10; i++) {
            result +=i+" *" +n + "=" +(i*n)+"\n";
        }
        return result;
    }
}

