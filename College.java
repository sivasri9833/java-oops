class College{
int age=5;
static int id=3;
int speed;
void run()
{
speed=20;

//System.out.println();
}
void display()
{

System.out.println(+speed);

}


public static void main(String args[]){
College c=new College();
System.out.println(c.age);
c.run();
c.display();
System.out.println(id);


}
}

