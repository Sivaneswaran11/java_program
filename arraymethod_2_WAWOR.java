import java.util.Scanner;
class arraymethod_2_WAWOR{
static void arraymethod2(int n){
Scanner scan=new Scanner(System.in);
int arr[]=new int[n];
for(int i=0;i<arr.length;i++){
arr[i]=scan.nextInt();
}
for(int i=0;i<arr.length;i++){
System.out.print(arr[i]);
}}
public static void main(String[] arg){
arraymethod2(5);}}