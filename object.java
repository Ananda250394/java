class add{

int a;
int b;

String name;   



// add(int x, int y , String d) {
//      a = x;
//     b = y;
//   name = d;

// }

void addition(int e, int d){

    int c= e+d;
    
System.out.println("added number was : " + c);

}

void name(String name2){

System.out.println("your name  is : " + name);

}


}


public class object {

    public static void main(String[] args) {
        
        add abc = new add();

        

        abc.addition(11,12);
        abc.addition(10,13);
        abc.name();
        
    }
}