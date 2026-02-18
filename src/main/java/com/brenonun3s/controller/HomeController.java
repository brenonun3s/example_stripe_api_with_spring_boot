package com.brenonun3s.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Value("${stripe.public.key}")
    private String stripePublicKey;
    
    @GetMapping
    public String index(Model model){
        model.addAttribute("stripePublicKey", stripePublicKey);
        return "index";
    }

    @GetMapping("/sucess")
    public String sucess(){
        return "sucess";
    }
}
