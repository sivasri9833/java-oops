import java.lang.*;
class Multiplication
{
   int add(int x,int y)
   {
    return x+y;
    }
  static int mul(int x,int y)           
   {
    return x*y;
   }
};

class Hello{
public static void main(String k[])
{
Multiplication m=new Multiplication();
System.out.println(m.add(2,3));
System.out.println(Multiplication.mul(3,4));

} }