import java.util.Scanner;
class Oddnumberloop{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the number limite");
int j=scan.nextInt();
int i=1;
while(i<=j){
  if(i%2!=0){
    System.out.println("odd numbers:"+i);
}
  else
    System.out.println("Even numbers:"+i);
i++;
}

}}