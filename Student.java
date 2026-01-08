class Student{
int vtuno;String name;
String dept;
String fname;
String mname;
long contactnumber;

float[] marks=new float[5];
float findCGPA(int Subjects){
float total=0.0f;
for(int i=0;i<marks.length;i++){
total+=marks[i];
}
float avg=total/Subjects;
return avg/10;
}
void printdetails(){ 
System.out.println(vtuno);
System.out.println(name);
}
Student(int vtuno, String name,String dept, Long contactnumber, String fname, String mname){
this.vtuno=vtuno;
this.name=name;
this.dept=dept;
this.contactnumber=contactnumber;
this.fname=fname;
this.mname=mname;
}
public static void main(String arg[]){
Student s1=new Student(23455,"Siva","CSE",2345678901l,"f","m");
s1.marks=new float[]{90,87,64,90,89};
float ans1=s1.findCGPA(8);
System.out.println(ans1);

Student s2=new Student(23454,"Sivah","IT",2345677801l,"k","l");
s2.marks=new float[]{90,89,67,92,93};
float ans2=s2.findCGPA(8);
System.out.println(ans2);

}
}



