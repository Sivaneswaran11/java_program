import java.util.Scanner;
class Rangeprime{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the range");
int a=scan.nextInt();
int b=scan.nextInt();
for(int K=a;K<b;K++){
int n=K;
if(n==1){
System.out.println("1 is prime or not a prime number");
continue;
}
int f=0;
for(int i=2;i<n;i++){
    if(n%i==0){
    f=1;
    break;
}
}
if(f==0)
System.out.println(K+" It is prime number");
}
}}