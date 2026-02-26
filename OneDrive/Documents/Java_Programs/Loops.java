import java.util.Scanner;
public class Loops {
    public static void main(String[] args) {
    
    //if the condition is true it print the output infinately 
    //if the condition is false it throws the error it will become dead code
    
    // int i=0;
    // for (System.out.print("1");true;System.out.print("+")){
    //   System.out.println(i);
    //   i++;
    // }
    
    
    // int i=0;
    // for (;;){
    //   System.out.print(i);
    // i++;
    // }



    // int i=0;
    // do{
    //     System.out.println(i);
    //     i++;
    // }while(false);



    //Multiplication table
    // int tab=5;
    
    // for(i=1;i<10;i++){
    //     System.out.println(i+"*"+tab+"="+(i*tab));
    // }
    
    //print even values
    // for(int i=1;i<=20;i++){
    //     if(i%2==0){
    //         System.out.println(i);
    //     }
        
    // }
    
    
    //factors
    
    Scanner sc=new Scanner(System.in);
    // int num1=sc.nextInt();
    // for (int i=1;i<=num1;i++){
    //   if(num1%i==0)
    //     System.out.println(i);
    // }


    //GUESS A NUMBER
    
    // for(;true;){
    //     int num=sc.nextInt();
    //     if(num==10){
    //         System.out.println("Yet got it...");
    //         break;
    //     }
    // }
    

    //ADD NUMBERS UNTIL USER ENTER 0 VALUE THEN ADD ALL ENTERED VALUES
    // int num=0;
    // int sum=0;
    // do{
    //     num=sc.nextInt();
    //     sum+=num;
    // }while(num!=0);
    // System.out.println(sum);


    //HOTEL MENU
    
    // int num=sc.nextInt("Enter the number :");
    // if(num==1){
    //     System.out.println("1.Dosa");
    //     double item=sc.nextLine("Enter the sub item number :")
    //     if(item==1.1){
    //         Sytem.out.println("1.1 Egg Dosa");
    //     }
    //     else if(item==1.2){
    //         Sytem.out.println("1.2 Onion Dosa");
    //     }
    //     else{
    //         Sytem.out.println("1.3 Masala Dosa");
    //     }}
    // else if(num==2){
    //     System.out.println("Rice");
    //     double item1=sc.nextLine("Enter the sub Rice item number :")
    //     if(item1==2.1){
    //         Sytem.out.println("2.1 Egg Rice");
    //     }
    //     else if(item1==2.2){
    //         Sytem.out.println("2.2 Tomato Rice");
    //     }
    //     else{
    //         Sytem.out.println("2.3 vegitable Rice");
    //     }}
    // else{
    //     if(num==3){
    //         Sytem.out.println("Idly");
    //     }
    //     else{
    //         Sytem.out.println("Exit");
    //     }
    // }

    // }
    // }

// NORMAL BREAK
    // for (int i=0;i<5;i++){
    //     for(int j=0;j<5;j++){
    //         if(j==i)
    //         break;
        
    //     System.out.println(i);
    // }
    // }


//LABLED BREAK
    // bye:
    // for (int i=0;i<5;i++){
    //     for(int j=0;j<5;j++){
    //         if(i==2)
    //         continue bye;
    //         System.out.println(i);
    // }
    // }

//Prime number generator with Labled Break
    Scanner sc = new Scanner(System.in);
        System.out.print("Enter limit: ");
        int limit = sc.nextInt(); 
        bye: 
        for (int num = 2; num <= limit; num++) {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    continue bye;
                }
            }
            System.out.print(num + " ");
        }
        


    }
}
