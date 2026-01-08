import java.util.Scanner;
class Calculator{
public static void main(String args[]){
Scanner scan=new Scanner(System.in);
System.out.println("Enter two numbers");
int num1=scan.nextInt();
int num2=scan.nextInt();
char choice = scan.next().charAt(0);
int ans=0;
switch(choice){

case '+':
	 ans=num1+num2;
         System.out.println("Result for Addition:"+ans);
         break;
case '-':ans=num1-num2;
         System.out.println("Result for Subraction:"+ans);
         break;
case '*':ans=num1*num2;
         System.out.println("Result for multiplation:"+ans);
         break;
case '/':if(num2!=0){
         ans=num1/num2;
         System.out.println("Result for divide:"+ans);}
         else{
         System.out.println("Enter the correct value");}
         break;
case '%':if(num2!=0){
         ans=num1%num2;
         System.out.println("Result for remainter:"+ans);}
         else{
         System.out.println("Enter the correct value");}
         break;
}
}}