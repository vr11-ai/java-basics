class L1
{
int a=30;
int b=40;
int c=a+b;
void show()
{
System.out.println(c);
}
}






class L2
{
int a=20;
void display()
{
System.out.println("inside the display function");
}
public static void main(String[] ar)
{
System.out.println("Welcome to the lab-01");
L2 a1 = new L2(); 
a1.display();

L1 a2 = new L1();
a2.show();
}



}
