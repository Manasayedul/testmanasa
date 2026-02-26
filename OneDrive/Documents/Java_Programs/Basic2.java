import java.util.Scanner;
/*class Animal{
    void speak(){
        System.out.println("Animal makes sound");

    }
}
class Dog extends Animal{
    @Override
    void speak(){
        System.out.println("Dog Barks");
    }
}
class Cat extends Animal{
    @Override
    void speak(){
        System.out.println("Cat meows");

    }
}
class Basic2{
    public static void main(String args[]){
        Animal ob[]=new Animal[3];
        ob[0]=new Dog();
        ob[1]=new Cat();
        ob[2]=new Animal();
    for(Animal obj:ob){
        obj.speak();
    }
        }
}                   */

// BY USING SUPER KEYWORD
/*class Animal{
    String dogname;
    Animal(String name){
        dogname=name;
        System.out.println("Animal created");
    
    }
}
class Dog extends Animal{
    Dog(String name){
        super(name);
    
        System.out.println("Dog created");
    }
}
class Basic2{
    public static void main(String args[]){
        Dog ob = new Dog("Buddy");
    }
}                */



/*class Animal{
    void speak(){
        System.out.println("Animal makes sound");

    }
}
class Dog extends Animal{
    
    void speak(){
        super.speak();
        System.out.println("Dog Barks");
    }
}
class Basic2{
    public static void main(String args[]){
        Dog ob = new Dog();
        ob.speak();
    }
}               */


//OVERLOADING AND OVERRIDING

/*class A{
    void speak(int i)
    {
        System.out.println("class A int i");
    }
    void speak(double d){
        System.out.println("class A double d");
    }
}
class B extends A{
    void speak(int i){
        System.out.println("class B int i");
    }
}
class Basic2{
    public static void main(String args[]){
        A ob=new A();
        ob.speak(1);
        ob.speak(5.9);
    }
}                   */


// UPCASTING AND DOWNCASTING

/*class A{
    void speak(int i)
    {
        System.out.println("class A int i");
    }
    void speak(double d){
        System.out.println("class A double d");
    }
}
class B extends A{
    void speak(int i){
        System.out.println("class B int i");
    }
}
class Basic2{
    public static void main(String args[]){
        A ob=new A(); //upcasting
        B obj=(B)ob;  //downcasting
        System.out.println(ob instanceof A);
         System.out.println(ob instanceof B);
          
    }
}                   */


// Abstract class
abstract class Laptop1{
    void display(){
        System.out.println("abs");

    }
    abstract void print();
}
class Basic extends Laptop1{
    void print(){
        System.out.println("basic");
    }
}
class Basic2{
    public static void main(String args[]){
        Laptop1 ob=new Laptop1();
        ob.display();
        ob.print();
    }
}

