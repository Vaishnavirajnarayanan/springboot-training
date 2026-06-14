package com.ex.mode;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Add1 {

    @GetMapping("/addd/{a}/{b}")
    public String displaysum(@PathVariable int a, @PathVariable int b) {
        int sum=a+b;
        return "Addition: " + sum;
    }

    @GetMapping("/sub/{a}/{b}")
    public String displaydiff(@PathVariable int a, @PathVariable int b) {
        int diff=a-b;
        return "Difference: " + diff;
    }

    @GetMapping("/mul/{a}/{b}")
    public String displaypro(@PathVariable int a, @PathVariable int b) {
        int product=a*b;
        return "Product: " + product;
    }

    @GetMapping("/div/{a}/{b}")
    public String displaydiv(@PathVariable int a, @PathVariable int b) {
        if(b==0){
            return "Cannot divide by zero";
        }
        int quotient=a/b;
        return "Quotient: " + quotient;
    }
    @GetMapping("/res/{a}/{b}")
    public String oddeven(@PathVariable int a, @PathVariable int b) {
        int res=a+b;
        if(res%2==0){
            return "Even";
        }
        else {
            return "odd";
        }
    }

    @GetMapping("/name/{name1}")
    public String namecheck(@PathVariable String name1) {
        String S=name1.toLowerCase();
        if(S.equals("vaishnavi")){
            return "Its Me";
        }
        else {
            return "Its not me";
        }
    }
    @GetMapping("/climate/{temp}")
    public String clim(@PathVariable int temp) {
        if(temp<0){
            return "Shivering";
        }
        else if(temp>=0 && temp<15){
            return "Chill";
        }
        else if(temp>=15 && temp<24){
            return "Happy";
        }
        else if(temp>=24 && temp<30){
            return "Towards hot";
        }
        else if(temp>=30 && temp<32){
            return "Hotter";
        }else{
            return "OMG";
        }
    }

    @GetMapping("/intro/{name}/{city}/{course}")
        public String intro(@PathVariable String name,@PathVariable String city,@PathVariable String course){
            return "hellooo, I am " +name+ " from " +city+ " ,welcome to " +course;
        }
}
