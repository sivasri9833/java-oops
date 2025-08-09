//author: venkateswari
import java.lang.*;
class Hello{
    int age;
    int height;   
   void assign()
	{
           age=5; height=6;
	}
     void display()
{
    System.out.print("age is:"+age+"height is:"+height);    
   }
}
class Simple(1){
public static void main(String j[])
	{
         Hello s=new Hello();
	 System.out.print("main method String called");
         s.display(); 
         s.assign();
         s.display();   
 	}
}