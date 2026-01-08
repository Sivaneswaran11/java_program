import java.util.Scanner;
class divitself_2{
public static void main(String[] arg){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the n value");
int n=scan.nextInt();
int org=n;
boolean div=true;
while(n!=0){
 int dig=n%10;
if(dig==0||dig%org==0){
div=false;
break;
}}
if(div){
System.out.println("yes");}
else{
System.out.println("no");
}}}