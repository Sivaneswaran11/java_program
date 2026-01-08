import java.util.Scanner;
class SumofEvennumber{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the limite");
int j=scan.nextInt();
int Sum=0;
int i=0;
while(i<=j){
if(i%2==0){
Sum=Sum+i;
}
i++;
}
System.out.println("Sum"+Sum);

}}