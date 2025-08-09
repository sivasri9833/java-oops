import java.lang.*;
//swap
import java.util.Scanner;
class Swap
{
   public static void main(String k[])
   {
      /*int a=Integer.parseInt(k[0]);
      int b=Integer.parseInt(k[1]);
      
    */
      Scanner s1=new Scanner(System.in);
      System.out.println("Enter a number");
      int j1=s1.nextInt();
      Scanner s2=new Scanner(System.in);
      System.out.println("ENter another number");
      int j2=s2.nextInt();
      Value v=new Value();
      v.jumble(j1,j2);
      //v.display();
      
    }

};



class Value
{ 
   int a,x,y,i,j,k;
   void jumble(int x,int y)
    { 
     System.out.println("before swapping:"+x+" "+y);
      a=x;
      x=y;
      y=a;
     //i=a;j=x;k=y;
     //display();
      System.out.println("After Swap"+x+" "+y);
     }
    void display()
    {
      System.out.println("After Swap"+j+" "+k);
    }
}