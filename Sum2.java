 import java.lang.*;
import java.util.Scanner;
//sum of two number
class Sum2
{
  public static void main(String args[])
  {
  Scanner s1=new Scanner(System.in);
  System.out.println("Enter a number");
  int j1=s1.nextInt();

  Scanner s2=new Scanner(System.in);
  System.out.println("ENter second number");
  int j2=s2.nextInt();

  Value v=new Value();
  v.add(j1,j2);
  v.display();
  }
  
   
};

class Value
{
   int a;
   void add(int x,int y)
    { 
      
      a=x+y;
    }
    void display()
    {
      System.out.println("Addition is"+a);
    }
}
