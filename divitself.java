import java.util.Scanner;
class divitself_2{
public static void main(String[] arg){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the n value");
int n=scan.nextInt();
int org=n;
int reverse=0;
int dig=0;
while(n<0){
 dig=n%10;
}
if(dig%org==0){
System.out.println("yes");}
else{
System.out.println("no");
}
}}