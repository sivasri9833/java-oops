import java.lang.*;
class Add
{
  int d=2,e=5,f;
  void sum()
  {
  f=e+d;
  System.out.println("from add class sum is"+f);
  }
}


class First
{
  int a,b,c;
  void assign()
  {
   a=4;b=56;
   }
  void mul()
  {
   c=a*b;
  }
  void display()
  {
   System.out.println("Multiplication of two numbers is" +c);
  }
}


class Work
{
   public static void main(String args[])
   {
    
    First k=new First();
    System.out.println("from main method");
    k.display();
    k.assign();
    k.mul();
    k.assign();
    k.display();
    
    Add p=new Add();
    p.sum();
    
    System.out.println("End of main method");

   }
}