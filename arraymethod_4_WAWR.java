import java.util.Scanner;
class arraymethod_4_WAWR{
static int[] arraymethod_4(int [] x){
return x;
}
public static void main(String[] arg){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();
int arr[]=new int[n];
for(int i=0;i<arr.length;i++){
arr[i]=scan.nextInt();
}
int y[]=arraymethod_4(arr);
for(int j=0;j<y.length;j++){
System.out.println(y[j]);
}
}}	