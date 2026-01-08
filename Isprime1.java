import java.util.Scanner;
class Isprime1{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();
int count=0;
for(int i=2;i<n;i++){
if(n%i==0){
System.out.println("Its is not a prime number");
count=1;
break;
}
}
if(count==0)
System.out.println("prime");
}}
