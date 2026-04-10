import java.util.Scanner;
class ATMpin
{
     public static void main(String[] args)
	{ 
	Scanner sc=new Scanner(System.in);
        int cpin=1234;
       
        System.out.println("Enter Pin:");
        int pin=sc.nextInt();

        if(cpin==pin){
                 System.out.println("correct..");
        }
        else {
               System.out.println("Wrong pin..");
        }
     }
}

        
