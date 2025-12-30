package org.example;

public class Laptop implements Computer {
    public Laptop() {
        System.out.println("Constructing Laptop");
    }

    public void compile() {
        System.out.println("Printing from laptop class");
    }
}
