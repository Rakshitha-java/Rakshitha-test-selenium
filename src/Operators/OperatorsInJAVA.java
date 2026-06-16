package Operators;

public class OperatorsInJAVA {
    public static void main() {

/*
        //arithmetic Operators
        int a = 10;
        int b = 10;
        int add = a + b;

        int sub = a - b;

        int multi = a * b;

        int div = a / b;

        int mod = a % b;
        System.out.println(add);
        System.out.println(sub);
        System.out.println(multi);
        System.out.println(div);
        System.out.println(mod);
*/
        /*
        //Logical Operators
        //AND
        String uname = "admin";
        String pword = "Test@12";
        if (uname.equals("admin") && pword.equals("Test@123")) {
            System.out.println("Login Success");

        } else {
            System.out.println("Login Unsuccess");
        }
        //OR
        String role="Manager";
        if(role.equals("Manager")||role.equals("Admin")){
            System.out.println("Access Granted");
        }else{
            System.out.println("Access Denied");

        }
        //NOT
        Boolean isBlocked=true;
        if(!isBlocked){
            System.out.println("User can login");
        }else{
            System.out.println("User cannot login");
        }
        */

        //Assignment Operator
        //=
        int num=10;
        //+=
        int totalamount=100;
        totalamount += 100;
        totalamount += 100;
        System.out.println(totalamount);

        //-=
        int Balance=1000;
        Balance-=100;
        System.out.println(Balance);

        //*=
        int Amount=1000;
        Amount*=100;
        System.out.println(Amount);

        //Relational Operators;
//=
        int generatedOTP=1234;
        int EnteredOTP=1234;

        if(generatedOTP==EnteredOTP){
            System.out.println("Valid OTP");
        }else {
            System.out.println("InValid OTP");
        }
//!=
        String oldpassword = "Hellow@123";
        String newpassword="Test@123";

        if(oldpassword!=newpassword){
            System.out.println("Password Changed");

        }
        //
        }


}
