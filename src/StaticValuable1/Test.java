package StaticValuable1;

public class Test {
    public static void main(String[] args) {
        Student.teacherName="xxxx";
        Student stu1=new Student();
        stu1.name="dodo";
        stu1.age=19;

        Student stu2=new Student();
        stu2.name="mty";
        stu2.age=20;
        stu2.teacherName="222222";

        System.out.println(stu1.name+","+stu1.age+","+stu1.teacherName);
        System.out.println(stu2.name+","+stu2.age+","+stu2.teacherName);


    }
}
