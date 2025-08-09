import java.lang.*;
import java.util.Scanner;
class Problem
{
   int a;
   void add(int x,int y)
   {  
     int sum=x+y;
     System.out.println(+sum);
	
    }
    void add(int x,int y,int z)
    {
      int sub=x-y;
     System.out.println(+sub);
	
	}
}
class Overlaod
{
   public static void main(String args[])
   {
     Scanner s1=new Scanner(System.in);
     int j1=s1.nextInt();
     Scanner s2=new Scanner(System.in);
     int j2=s2.nextInt();
     Problem p=new Problem();
     p.add(j1,j2);
    }
}