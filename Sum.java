import java.lang.*;
import java.util.Scanner;
//sum of a number
class Sum
{
  public static void main(String args[])
  {
  Scanner s=new Scanner(System.in);
  System.out.println("Enter a number");
  int j=s.nextInt();
  Value v=new Value();
  v.add(j);
  v.display();
  }
  
   
};

class Value
{
   int a;
   void add(int x)
    { 
      
      a=2+x;
    }
    void display()
    {
      System.out.println("Addition is"+a);
    }
}
