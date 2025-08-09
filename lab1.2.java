import java.lang.*;
import java.util.Scanner;
class Menu
{
  public static void main(String args[])
  System.out.println("Menu");
  System.out.println("Enter a Number");
  Scanner n=new Scanner(System.in);
  int c=n.nextInt();
  while(m<=10)
  {
    System.out.println("Enter menu");
    Scanner s=new Scanner(System.in);
    int m=s.nextInt();
    
    Program p=new Program();

    switch(m)
     case 1:
         p.even(c);
     case 2:
         p.digits(c);
     case 3:
         p.evendig(c);
     case 4:
         p.sum(c);
     case 5:
         p.product(c);
     case 6:
         p.reverse(c);
     case 7:
         p.palindrome(c);
    default: 
         System.out.println("enter valid choice");
       
   }
}

class Program
{
   void even(c)
    {
      if(c%2==0)
      {
        System.out.println("Even number");
      }
      else
      {
         System.out.println("Not even");
      }
     }
   
   void digits(c)
   {
     int count,a;
     count=0;
     while(c!=0)
     {
       a=c%10;
       count=count+1;
       c=c/10;
     }
     System.out.println("count"+count);
    }
   


   void evendig(c)
   {
     int count;
     count=0;
     while(c!=0)
     {
       a=c%10;
       if(a%2==0);
        {
         count=count+1;
        }
       c=c/10;
      }
    Ststem.out.println("No of even digits:"+count);
   }


  void sum()
   {
     int sum;
     sum=0;
     while(c!=0)
     {
       a=c%10;
       sum=sum+a;
       c=c/10;
     }
    System.out.println("Sum"+sum);
   }

 
  void product()
   {
     int pro;
     pro=1;
     while(c!=0)
      {
        a=c%10;
        pro=pro*a;
        c=c/10;
       }
     System.out.println("Product"+pro);
    }



  void reverse()
  {
    int rev;
    while(c!=0)
     {
       a=c%10;
       rev=rev*10+a;
       c=c/10;

      }
     System.out.println("Reverse"+rev);
   }


  void palindrome()
   {
     int rev,temp;
     c=temp;
     while(c!=0)
     {
       a=c%10;
       rev=rev*10+a;
       c=c/10;
      }
      if(rev==temp)
        {
          System.out.println("Given number is a palindrome");

         }
      else
       {
          System.out.println("Not a palindrome");
         }
    }

}