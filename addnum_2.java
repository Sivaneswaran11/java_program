import java.util.Scanner;
class addnum_2{
public static void main(String[] arg){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the five number");
int n=scan.nextInt();
int sum=0;
for(int i=0;n>0;i++){
int dig=n%10;
sum=sum+dig;
n=n/10;
}
System.out.println(sum);
}}