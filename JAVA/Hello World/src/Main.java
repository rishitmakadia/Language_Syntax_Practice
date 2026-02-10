import java.util.*;

class Animal
{
    void eat(){
        System.out.println("Eating...");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Barking...");
    }
}

class Main{
    public static void main(String args[])
    {
        Dog d=new Dog();
        d.bark();
        d.eat();
    }
}

// public class Main {
//     public static void main(String[] args){
//         System.out.println("Hello World!!!");
//     }
// }