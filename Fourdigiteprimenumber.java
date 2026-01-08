import java.util.Scanner;
class Fourdigiteprimenumber{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the range");
int a=scan.nextInt();
int b=scan.nextInt();
for(int g=a;g<b;g++){
int n=g;
if(n==1){
System.out.println("1 is prime and not a prime number");
continue;
}
int k=0;
for(int i=2;i<n;i++){
   if(n%i==0){
   k=1;
   break;
}
}
if(k==0)
{
if(g>=1000)
System.out.println(g);
}
}
}
}

