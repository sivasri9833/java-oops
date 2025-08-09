import java.lang.*;
class Area
{
  public static void main(String r[])
  {
   if(r.length!=1)
   {
    System.out.println("please enter 1 value");
   }
  else
  {
//System.out.println(+r[0]);
   Circle c=new Circle();
   double d=Double.parseDouble(r[0]);
   c.area(d);
   }
  }
};





class Circle
{
   double r,res;
   void area(double x)
   {
    r=x;
    cal();
    }

   void cal()
   {
   res=3.14*r*r;
   display();
    }
   void display()
   {
    System.out.println("area:"+res);
     }
}