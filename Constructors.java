import java.lang.*;
import java.util.Scanner;
/*class Rgukt
{
   Rgukt(int x,int y)
   {
     int year=x;
      int age=y;
     System.out.println("year"+x+"age"+y);
     }
   

}*/
class Rguk
{
   int year;
   int age;
   String name;
   Rguk(int x,int y,String n)
   {
      year=x;
      age=y;
      name=n;
      
     }
   void display()
	{
		System.out.println("year"+year+"age"+age+"name"+name);
	}
   

}

class Constructors
{
  
   public static void main(String args[])
   { 
    System.out.println("Entre details of year,age,name:");
    Scanner s1=new Scanner(System.in);
    int j1=s1.nextInt();
    int j2=s1.nextInt();
     String j3=s1.next();
     Rguk r=new Rguk(j1,j2,j3);
	r.display();
    }
}

