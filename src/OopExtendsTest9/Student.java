package OopExtendsTest9;

public class Student extends Person{
    String grade;

    public Student(){
        System.out.println("父类空参构造执行了");
    }

    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
        System.out.println("子类STUDENT全参构造执行");
    }
}
