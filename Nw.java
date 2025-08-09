import java.lang.*;
import java.util.Scanner;
class Nw
{
   public static void main(String args[])
   {
     Scanner s=new Scanner(System.in);
     System.out.println("enter  a num");
     int n=s.nextInt;

     

     if(n<0)
     System.out.println("num is invalid");
     else if(n>999)
     System.out.println("num is invalid");
     else
     {
       int a,b,c;
       a=n%10;
       n=n/10;
       b=n%10;
       n=n/10;
       c=n%10;
       n=n/10;
      
       
     }
     
    
    String ones[] =  {"Zero", "One", "Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten","Eleven","Twelve","Thiteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};
                       

      String tens[]=  {"Ten", "Twenty" ,"Thirty","Forty" ,"Fifty"               ,"Sixty","Seventy", "Eighty","Ninty"};
     String hun={"Hundred"};

    if(n<20)
    System.out.println(ones[n]);
    else if(n<100)
    System.out.println(tens[b]+ones[a]);
    else 
    System.out.println(ones[c]+hun+tens[b]+ones[a]);
    
    }
}