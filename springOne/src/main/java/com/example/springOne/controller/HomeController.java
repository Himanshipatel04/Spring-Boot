package com.example.springOne.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HomeController {

    @RequestMapping("/")
    public String home(){
        return "Hello from himi";
    }

    @RequestMapping("/about")
    public String about(){
        return "Hello from about";
    }
}


//@Controller //returns page
//public class HomeController {
//
//    @RequestMapping("/")
//    @ResponseBody // to depict you are returning a response not a jsp page
//    public String greet() {
//        return "Hello from himi";
//
//    }
//}