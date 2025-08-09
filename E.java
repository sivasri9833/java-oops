import java.lang.*;
import java.util.Scanner;
class Student
{
   int age,id;
   char name;
   Student(int age,int id,char name)
    {
     this.age=age;
     this.id=id;
     this.name=name;
      System.out.println("age"+age+"id"+id+"name"+name);
    }
    
}
class E
{
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    int j1=sc.nextInt();
    //Student s=new Student(j1);

    Scanner sc2=new Scanner(System.in);
    int j2=sc2.nextInt();
    //Student s=new Student(j1,j2);
    
   Scanner sc3=new Scanner(System.in);
   char j3=sc3.nextChar();
   Student s=new Student(j1,j2,j3);
    
    
    
    
  }
}