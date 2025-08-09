import java.lang.*;
import java.util.Scanner;
class Numprime
{
  int i,k,count=0;
  void check(int x,int y)
  {
    for(k=x;k<=y;k++)
    {
    for(i=2;i<k;i++)
     {
       if(x%i==0)
          {
            count=count+1;
          }
      
      if(count==0)
       {
          System.out.println("Prime"+i);
       }
     }
     }


   }
    
};



class Prime
{
   public static void main(String k[])
   {    
       int a=Integer.parseInt(k[0]);
       int b=Integer.parseInt(k[1]);
      /*
      Scanner s1=new Scanner(System.in);
      System.out.println("Enetr 1st value");
      int j1=s1.nextInt();
      Scanner s2=new Scanner(System.in);
      System.out.println("Enetr last value");
      int j2=s2.nextInt();*/
      Numprime n=new Numprime();
      n.check(a,b);

     
   }
}