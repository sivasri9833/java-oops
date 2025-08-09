 import java.lang.*;
import java.util.Scanner;
class Problem
{
  int a;
  void opp(int x,int y)
   {
     int sum=x+y;
     System.out.println("sum"+sum);
   }
   
}


class Solution
{

    int a;
    void opp(int x,int y)
    {
       int sub=x-y;
      System.out.println("sub"+sub);
     }
    
}

class Override
{
   public static void main(String args[])
    {
      Scanner s1=new Scanner(System.in);
      int j1=s1.nextInt();
       Scanner s2=new Scanner(System.in);
       int j2=s2.nextInt();
      Problem p=new Problem();
      p.opp(j1,j2);
      Solution s=new Solution();
      s.opp(j1,j2);
      
    }
}