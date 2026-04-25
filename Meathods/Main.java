class GetSet{

private String name;

public String getName(){
 return name;

}


public void setName(String name){
this.name = name;

}


}




public class Main{

public static void main(String args[]){

GetSet st = new GetSet();

st.setName("jhon");

System.out.println(st.getName());


}


}