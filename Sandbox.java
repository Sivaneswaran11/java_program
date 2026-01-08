import java.util.Scanner;
class Sandbox{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter a number");
int n=scan.nextInt();
System.out.println("*".repeat(n));
for(int i=0;i<n/2;i++){
System.out.println(" ".repeat(i+1)+"*".repeat(n-2-2*i));
}
for(int j=0;j<n/2;j++){
System.out.println(" ".repeat(n-4-j)+"*".repeat(j+1)+"*".repaet(j));

}
System.out.println("*".repeat(n));

}
}
