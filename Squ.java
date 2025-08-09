import java.lang.*;
import java.util.Scanner;
class Square
{
  int f,c;   
  void assign(int x)
  {
    f=x;
  }
  void mul()
  {
    
    c=f*f;
  }
  void display()
  {
     System.out.println("ans:"+c);
  }

}

class Squ
{
    public static void main(String k[])
    {
      Scanner s=new Scanner(System.in);
      int j=s.nextInt();
      Square t=new Square();
      //int a=Integer.parseInt(k[0]);
      t.assign(j);
      t.mul();
      t.display();
      
      
     }
}