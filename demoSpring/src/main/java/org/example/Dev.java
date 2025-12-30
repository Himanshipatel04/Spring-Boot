package org.example;

public class Dev {

    public Dev() {
        System.out.println("Constructing Dev");
    }

//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public Dev(int age) {
//        this.age = age;
//    }
//
//    private int age;

//    public Laptop getLaptop() {
//        return laptop;
//    }
//
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }
//
//    private Laptop laptop;
//
//    public Dev(Laptop laptop) {
//        System.out.println("Constructing Dev");
//        this.laptop = laptop;
//    }
//
//    public void build() {
//        laptop.compile();
//        System.out.println("Building an awesome project");
//    }


    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    private Computer comp;



    public void build(){
        comp.compile();
        System.out.println("Building an awesome project");
    }
}
