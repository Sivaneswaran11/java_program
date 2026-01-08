import java.util.Scanner;
class arraymethod_1_WOAWOR{
static void arraymethod(){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();
int arr[]=new int[n];
for(int i=0;i<n;i++){
arr[i]=scan.nextInt();}
for(int i=0;i<arr.length;i++){
System.out.print(arr[i]);
}
}
public static void main(String[] arg){
//Scanner scan=new Scanner(System.in);
arraymethod();
}}