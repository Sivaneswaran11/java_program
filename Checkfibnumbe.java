import java.util.Scanner;
class Checkfibnumber{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();
int number=scan.nextInt();
int a=0,b=1;
while(b<n){
int temp=a+b;
a=b;
b=temp;
}
if(isFibonacci(number))
   System.out.println("it is fib number");
else
System.out.println("it is fib not number");
}
}

