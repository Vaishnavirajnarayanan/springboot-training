package com.ex.mode;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class H {
    @GetMapping("/myhtml")
    public String sayhello(){
//        return "<h1>Vaishnavi</h1>";
//        return"<p>Future Proof your cyber security career webinar StudAI Elev8 workshop</p> <h1> Certificate Awarded </h1>";
//        return"<p>Future Proof your cyber security career webinar StudAI Elev8 workshop</p>"
//                +
//                "<h1> Certificate Awardeddd </h1>";
//        return "<img src='image3.jpeg'>";
        return "<img src='img/image3.jpeg'> <img src='img/Screenshot 2026-06-02 141850.png'>";

        }
    }
