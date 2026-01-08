import java.util.Scanner;
class Table{
public static void main(String arg[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the n value:");
int n=scan.nextInt();
int i=1;
while(i<=20){
System.out.println(i+"x"+n+"="+n*i);
i++;
}
}}