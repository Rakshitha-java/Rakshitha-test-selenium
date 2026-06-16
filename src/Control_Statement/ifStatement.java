package Control_Statement;

public class ifStatement {

   public static void main() {

       //If
       int age=18;
   if(age>=18){
       System.out.println("Eligible to vote");
   }

   //if else
       age=6;
       if(age>=18)
       {
           System.out.println("Eligible to vote");
       }
       else
       {
           System.out.println("UnEligible to vote");
       }
       //If else if (Ladder)
       int mark = 82;
       if(mark>=90){
           System.out.println("Grade A");
       }else if(mark>=75){
           System.out.println("Grade B");
       }else if(mark>=50) {
           System.out.println("Grade C");
       }else{
           System.out.println("Grade D");
       }
       //Nested if
       boolean loginsuccess=true;
       double balance=5000;
       if(loginsuccess){
           if(balance>=1000){
               System.out.println("Withdraw amount");
           }
           else{
               System.out.println("Unable to Withdraw amount");
           }
       }
//Ternary
       age=8;
       String result=(age>=18)?"Adult":"Minor";
       System.out.println("Eligible");

   }
}
