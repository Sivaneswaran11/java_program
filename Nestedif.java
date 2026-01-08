import java.util.Scanner;
class Nestedif{
public static void main(String arg[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter two number");
int num1=scan.nextInt();
int num2=scan.nextInt();
int sum=num1+num2;
if(sum==0){
System.out.print("ZERO");
}
else if(sum>0){
System.out.print("sum is positive number"+sum*sum);
}
else{
System.out.print("sum is negative number"+sum*sum*sum);
}
}
}