package OopExtendsTest9;

public class Teacher extends Person{
    String subject;

    public Teacher(){
        System.out.println("子类teacher空参构造执行");
    }

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
        System.out.println("子类teacher全参构造执行");
    }

}
