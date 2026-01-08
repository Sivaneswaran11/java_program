import java.util.Scanner;
class Checkfibnumer{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();
int a=0,b=1;
while(b<n){
int temp=a+b;
a=b;
b=temp;
}
if(b==n)
   System.out.println(n+"it is fib number");
else
System.out.println(n+"it is  not fibnumber");
}
}

