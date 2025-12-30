package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component //managed bean
public class Hello{
    @Autowired
    @Qualifier("desktop")
    Computer com; //confused if two classes implement computer

    // we can solve by just providing exact reference or removing component from one of them
    // what if we want both then? @Primary in case of confusion this class will be preferred
    // or u can use @Qualifier

    public void greet(){
        com.compile();
        System.out.println("Hello with no errors");
    }
}




// public class Hello {

//     @Autowired //field injection
//     private Laptop lap;

//     // public Hello(Laptop lap){ //constructor injection
//     //     this.lap = lap;
//     // }

//     // @Autowired
//     // public void setLap(Laptop lap){
//     //     this.lap = lap; //error without autowired
//     // }

//     public void greet(){

//         lap.compile();
//         System.out.println("Hello world ");
//     }
// }
