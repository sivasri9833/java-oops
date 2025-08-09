 import java.lang.*;
import java.util.Scanner;
class Payment
{
      int amount;
      Payment(int amount)
      {
       this.amount=amount;
       }

      int success()
      {
      if(amount!=1^amount!=2)
       {
         return 1;

       }
      else
      {
         return 0;
      }
      }


}






class Actualexe
{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter integer value:");
int j=s.nextInt();
Payment p=new Payment(j);
System.out.println(p.success());
}


}