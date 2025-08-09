import java.lang.*;
import java.util.Scanner;
class Bank3
{
  public static void main(String args[])
  {
   int amount;
   amount=15000;
   System.out.println("Enetr account number:");
   Scanner a=new Scanner(System.in);
   long p=a.nextLong();
   System.out.println("Account no:"+p);
   System.out.println("Amount in the account"+amount);
   
   System.out.println("1.Transfer\n");
   System.out.println("2.Withdraw\n");
   System.out.println("3.Balance\n");
  
     Money m=new Money();
    
    int o;
    do
    {
       System.out.println("Enetr option:");
       Scanner b=new Scanner(System.in);
       o=b.nextInt();
      switch(o)
     {
         case 1:
         int c2,x;
         m.transfer(p,amount);
         x=amount-c2;
         System.out.println("Balance"+x);
         break;
        case 2:
          m.withdraw(p,amount);
         break;
        case 3:
          m.balance(amount);
          break;
        default:
           System.out.println("Enetr valid option");
      }
    
     }while(o<=2);
   }
   
} 

class Money
{
  void transfer(long p,int amount)
  {
    
   System.out.println("ACCOUNT NO:"+p);
   System.out.println("BALANCE:"+amount);
   
   System.out.println("Enter the account number:");
   Scanner s1=new Scanner(System.in);
   double c1=s1.nextDouble();
   System.out.println("Eneter the amount:");
   Scanner s2=new Scanner(System.in);
    c2=s2.nextInt();
    if(c2>amount)
    {
     System.out.println("Not enough amount to transfer");
     }
    else
    {
     System.out.println("Successfully transferred");
    
    }
    
    
    //return amount;
    
   }
   
  void withdraw(long p,int amount)
   {
     
     System.out.println("ACCOUNT NO:"+p);
     System.out.println("BALANCE:"+x);
     System.out.println("Enter the amount to be withdrawed");
     Scanner t=new Scanner(System.in);
     int w=t.nextInt();
     if(w>amount)
      {
        System.out.println("Invalid amount   ");
       }
       else
       {
         System.out.println("Successfully withdrawed\n");
         System.out.println("collect your money\n");
        }
       
         amount=amount-w;
         //return amount;
         System.out.println("Balance"+amount);
         
				
    }
     

    void balance(int amount)
    {
      
     System.out.println("Balance"+amount);
         System.out.println("------\n");
         
     }


}