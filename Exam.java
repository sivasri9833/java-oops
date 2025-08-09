import java.lang.*;
import java.util.Scanner;
class Student
{
  Student(int id,char nama[],char branch[])
  {
    int id;
    char nama[];
    char branch[];
   System.out.println("id"+id+"nama"+nama+"branch"+branch);
   }
}
class Exam
{
  public static void main(String k[])
  {
   Scanner t=new Scanner(System.in);
   int j1=t.nextInt();
   Scanner t=new Scanner(System.in);
   char j2=t.nextChar();
    Scanner t=new Scanner(System.in);
   char j3=t.nextChar();
   Student s1=new Student();
   System.out.println("Enetr id");
   s1.Student(j1,j2,j3);
  
   }
}
