package com.example.di;

// import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
// @Primary - whenever u want to create bean
public class Laptop implements Computer{
    public void compile(){
        System.out.println("Compile with laptops");
    }
}
