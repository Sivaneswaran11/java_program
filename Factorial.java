import java.util.Scanner;
class Factorial{
public static void main(String arg[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the value for n:");
int n=scan.nextInt();
int fact=1;
int i=1;
while(i<=n){
fact=fact*i;
i++;
}
System.out.println(fact);
}}