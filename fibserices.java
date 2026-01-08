import java.util.Scanner;
class fibserices{
public static void main(String [] arg){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the n value");
int n=scan.nextInt();
int a=0;
int b=1;
int c;
for(int i=1;i<=n;i++){
System.out.println(a+" ");
c=a+b;
a=b;
b=c;
}}}