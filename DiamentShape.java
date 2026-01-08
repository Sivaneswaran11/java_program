import java.util.Scanner;
class DiamentShape{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter the odd number");
int n=scan.nextInt();
if(n%2!=0){
for(int i=0;i<n/2;i++){
System.out.println(" ".repeat(n/2-i)+"*".repeat(2*i+1));
}
System.out.println("*".repeat(n));
for(int j=0;j<n/2;j++){
System.out.println(" ".repeat(j+1)+"*".repeat(n-2-2*j));
}
}
else
System.out.println("invalid input");
}
}
 