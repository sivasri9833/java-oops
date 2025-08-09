import java.lang.*;
class Main
{


public static void main(String k[])//program driver
{
System.out.println("From main method");
System.out.println("End of main method");
main(3);
//main(5.5f);
}


public static void main(int x)
{
System.out.println("int method");
main();
}


public static void main(float j)
{
System.out.println("float method");
}

public static void main()
{
System.out.println("No argparameters method");
main(5.5f);
}
}
