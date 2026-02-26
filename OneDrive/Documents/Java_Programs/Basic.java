import java.util.Scanner;
class Basic{
    // String name;
    // int rollNo;
    // String dept;
    // String Native;

    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     Basic ob=new Basic();
    //     Basic obj[]=new Basic[2];
    //     obj[0].name="Manasa";
    //     obj[0].dept="DS";
    //     obj[0].rollNo=11;
    //     obj[0].Native="PLVD";

    //     obj[1].name="Mahi";
    //     obj[1].dept="AI";
    //     obj[1].rollNo=12;
    //     obj[1].Native="KDP";


// CONSTRUCTOR

//  Basic(){  //default 
         
//          }
// Basic (double amount){     //Parameterized
//     System.out.println(amount);
//     System.out.println("double");
//     }
//     Basic (int amount,int gst){    //Constructor overloading
        
//         System.out.println(amount+gst);
//     }
//     Basic (String amount,int gst){    //Constructor overloading
        
//         System.out.println(amount+gst);
//     }
//     public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       Basic ob =new Basic();
//       Basic obj=new Basic(100.34);



//Copy constructor
int laptop;
Basic(){

}
Basic(int value){
    //this();
    //this(value+20.4);
    System.out.println("int parameter");
}
Basic(double num){
    //this();
    this((int)num);
    System.out.println("double Parameter");
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    Basic obj =new Basic(50.6);


}

}

