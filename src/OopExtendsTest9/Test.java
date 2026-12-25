package OopExtendsTest9;

public class Test {
    public static void main(String[] args) {
        Student stu=new Student("dodo",19,"2年级");
        System.out.println(stu.name+","+stu.age+","+stu.grade);

        Teacher te=new Teacher("mty",20,"二年级");
        System.out.println(te.name+","+te.age+","+te.subject);


    }
}
           