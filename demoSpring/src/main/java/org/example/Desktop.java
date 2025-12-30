package org.example;

public class Desktop implements Computer{
    public Desktop() {
        System.out.println("Constructing Desktop");
    }

    public void compile() {
        System.out.println("Printing from Desktop class");
    }
}
