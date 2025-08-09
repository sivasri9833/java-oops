import java.lang.*;
import java.util.Scanner;
class Words
{
  public static void main(String args[])
  {
    int a,b,count;
    count=0;
    Number n=new Number();
    n.take(a);
    while(a!=0)
    {
     b=a%10;
     count=count+1;
     a=a/10;
     }
     if(b==1)
      {
        System.out.println("One");
       }
      else if(b==2)
      {
       System.out.println("Two");
       }
      else if(b==3)
      {
       System.out.println("Three");
       }
      else if(b==4)
      {
       System.out.println("four");
       }
      else if(b==5)
      {
       System.out.println("five");
       }
       else if(b==6)
      {
       System.out.println("six");
       }
       else if(b==7)
      {
       System.out.println("seven");
       }
       else if(b==8)
      {
       System.out.println("Eight");
       }
       else if(b==9)
      {
       System.out.println("nine");
       }


    
    
  }
}




class Number
{
   
   void take(int num)
   {
    Scanner s=new Scanner(System.in);
    int num=s.nextInt();
    
    }
}



































 