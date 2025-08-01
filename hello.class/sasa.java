class student {
    int rollno;
    String name;
    int marks;
}
public class sasa {
    public static void main(String[] args) {
        student s1=new student();
        s1.rollno=1;
        s1.name="karisa";
        s1.marks=99;
      student s2=new student();
        s2.rollno=2;
        s2.name="hagabimana";
        s2.marks=87;
  student s3=new student();
        s3.rollno=3;
        s3.name="karisa";
        s3.marks=76;
        student student []=new student[3];
        student[0]=s1;
        student[1]=s2;
        student[2]=s3;
        for( student stud :student)
{
System.out.println(stud.name +":"+stud.marks );
    }


    
}
}


    

