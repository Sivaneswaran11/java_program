class Fibnumber{
public static void main(String args[]){
int a=1;
int b=1;
//int c=0;
int n=100;
while(n>0){
int c=a+b;
if(c>=100 && c<1000){
System.out.println(c);
//c=1000;
//continus;
}
n--;
a=b;
b=c;
}
}
}

