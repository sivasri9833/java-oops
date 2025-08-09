import java.lang.*;
class Fcmd
{
public static void main(String k[])
{

if(k.length!=2)
{
System.out.println("Please Enter two numbers");
}
else
{


//for(int i=0;i<k.length;i++)
//{
//System.out.println(i+" position:"+k[i]);



System.out.println(k[0]);
System.out.println(k[1]);


int a=Integer.parseInt(k[0]);
int b=Integer.parseInt(k[1]);
//add(2+3=23)

System.out.println("addition  before wrapper class/typecasting/string type is"+(k[0]+k[1]));
System.out.println("addition after typecasting/int type"+(a+b));

//jumbling
//System.out.println("3th position:"+k[3]);
//System.out.println("7th position:"+k[7]);
// }





}
}
}