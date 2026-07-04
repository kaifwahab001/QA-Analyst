package com.kaifwahab.ecommerce;

public class Practise {
    public static void main(String[] args) {

        User user1 = new Kaif("kaif",21);
        user1.getName();
    }



}

interface User{
    void getName();
    void getAge();
}

class Kaif implements User{
    final private String name;
    final private int age;

     Kaif(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public void getName() {
        System.out.println(this.name);
    }

    @Override
    public void getAge() {
        System.out.println(this.age);
    }
}


