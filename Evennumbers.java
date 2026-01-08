import java.util.Scanner;
class Evennumbers{
public static void main(String arg[]){
Scanner scan=new Scanner(System.in);
int N=scan.nextInt();
int i=0;
while(i<=10){
if(i%2==0)
    System.out.println("Even numbers"+i);
else
    System.out.println("odd numbers"+i);
i++;
}
}
}