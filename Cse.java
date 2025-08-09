import java.lang.*;
class Mul
{
int a,b,c;
void assign()
{
a=3;b=4;
}
void multiply()
{
c=a*b;
}
void display()
{
System.out.println("Multiplication of numbers:"+c);
}
}




class Add
{
int c=10,d=20,f;
static int g=30;     //static 
static void sum()    //static
{
Add a=new Add();
a.f=a.c+a.d+g;            //instance so we need to create object

System.out.println("Add is:"+a.f);
}


void imul()//Rule4
{
Add.sum();
}

static void sub()
{
sum();
}

void jmul()
{
imul();
sub();//with class 
}

}




class Cse
{
public static void main(String k[])
{

System.out.println("From main method");
Mul m=new Mul();
m.assign();
m.multiply();
m.display();
//Add.sum();
Add j=new Add();
j.imul();
j.jmul();
Add.sub();//with class name



}
}

