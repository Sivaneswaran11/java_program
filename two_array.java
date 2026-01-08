import java.util.Scanner;
class two_array{
 public static void main(String [] arg){
Scanner scan=new Scanner(System.in);
int a=scan.nextInt();
int b=scan.nextInt();
int arr[][]=new int[a][b];
for(int i=0;i<a;i++){
for(int j=0;j<b;j++){
arr[i][j]=scan.nextInt();
}
}
for(int i=0;i<arr.length;i++){
for(int j=0;j<arr[i].length;j++){
System.out.print("*"+" ");
}}
System.out.println();
}}