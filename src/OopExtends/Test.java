package OopExtends;

public class Test {

    public static void main(String[] args) {
        Student s=new Student();
        s.name="dodo";
        s.age=19;
        s.grade="1";
        System.out.println("啊啊啊"+s.name);
        s.eat();
        s.Study();

        Teacher t=new Teacher();
        t.name="mty";
        t.age=20;
        t.subject="java";
        t.eat();
        t.teache();
    }
}
