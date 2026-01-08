import java.util.Scanner;
class Days{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the day");
String day=scan.next();
if(day.equals("M")||day.equals("T")||day.equals("W")||day.equals("Th")||day.equals("F")){
System.out.println("Working day");
}else if(day.equals("Sat")){
System.out.println("Willing to work");
}
else if(day.equals("Sunday")){
System.out.println("not a working day");
}else{
System.out.println("Invalid input");
}
}}