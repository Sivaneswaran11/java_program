import java.util.Scanner;
class reverse_2{
public static void main(String[] arg){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the n value");
int n=scan.nextInt();
int org=n;
int reverse=0;
while(n<0){
int dig=n%10;
reverse=reverse*10+dig;
n=n/10;
}
System.out.print(reverse);
if(org==reverse){
System.out.println("true");}
else{
System.out.println("false");}
}}