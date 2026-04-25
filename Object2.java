import  java.util.Scanner;

class Abc{

int a;
int b;
 
void add()
{

int c = a+b;

System.out.println("addition of the number number : " + c);

} }

class bcd {

int a;
int b;

void minus() {

int d = a-b;

System.out.println("subraction of the number : " + d);

}


}


public class object2{



public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter number a");
int a = sc.nextInt();
System.out.println("Enter number b");
int b = sc.nextInt();


Abc objN = new Abc();
bcd objn1 = new bcd();

objN.a = a;
objN.b = b;

objn1.a = a;
objn1.b = b;


objN.add();
objn1.minus();


}


}