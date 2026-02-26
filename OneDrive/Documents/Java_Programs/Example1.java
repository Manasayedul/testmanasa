import java.util.Scanner;
/*class A{
    A(){
    System.out.println("A");
    }
}
class B extends A{
    B(){
        this(10);
    }
    B(int i){
        super();
        System.out.println("B");

    }
}
class Example1{
    public static void main(String args[]){
        B ob=new B();

    }
}                 */


//  SUPER V/S THIS FOR METHODS/FEILDS:
/*
class A{
    void who(){
        System.out.println("Parent");
    }
}
class B extends A{
    @Override
    void who(){
        System.out.println("child");

    }
    void test(){
        this.who();
        super.who();
    }
}
class Example1{
    public static void main(String args[]){
        B ob=new B();
        ob.test();
    }
}
*/


//  BY USING CLASSNAME ACCESS THE STATIC VALUE
/*
class Example1{
    static final int MAX_USERS=100;
    public static void main(String args[]){
        Example1 ob=new Example1();
        System.out.println(Example1.MAX_USERS);
    }
}
*/

/*
class Example1{
    int instanceVar=10;
    static void myMethod(){
        System.out.println(this.instanceVar);
    }
}
*/


// STATIC FACTORY METHOD
/*class laptop{
    laptop(){

    }
}
class Example1 extends laptop{    //can't inherit class
    public static void main(String args[]){
    Example1 ob=new Example1();
    laptop obj=new laptop();
}
}
*/


/*
class Example1{
    static String Username=name;
    static String Userrole="ADMIN";
}
public static Basic createAdmin(String name){
    return new Basic(name);
}
static void display(){
    System.out.println("User:"+Username+" Role:"+Userrole);
}

public static void main(String args[]){
    Example1.createAdmin("Alice");
    Basic.display();
}

*/



/*
class Example1{
    private static Example1 instance;
    public static Example1 getInstance(){
        if(instance==null)
            instance=new Example1();
        return instance;
    }
    private Example1(){

    }
    public static void main(String args[]){
        Example1 s1=Example1.getInstance();
        System.out.println(s1);
        Example1 s2=Example1.getInstance();
        System.out.println(s2);
        System.out.println(s1==s2);
    }
}                   */


//  THIS AS A METHOD ARGUMENT

class Service{
    static void process(Task t){
        System.out.println(t);

    }
}
class Task {
    static Task o=new Task();
    static void start(){
        Service.process(o);

    }
}
class Example1{
    public static void main(String args[]){
          
        Task.start();
}
}
