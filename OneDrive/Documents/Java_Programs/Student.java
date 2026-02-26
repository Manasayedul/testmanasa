import java.util.Scanner;
class Student{
    String name;
    int id;
    Student(String name,int id)
    {
        this.name=name;
        this.id=id;
    }
    void display(){
        System.out.println("name: " + name + " id: " + id);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        Student s=new Student("Manu",1);
        s.display();
    }
}
