package FinalTest;

public class FinalTest {
    static void main(String[] args) {
        /*
        final修饰变量，此时叫做常量
        1.只能被赋值一次，且无法再次修改
        2.常量名大写，多个单词之间用下划线隔开

        细节：
            基本数据类型：byte short int long float double char boolean变量里记录的真实的值
            除了上面四类八种，其他所有的数据类型都是引用类型
            不可改变的是内存地址，可变的是属性值
         */
        //定义一个常量
        final int NUMBER=100;
        System.out.println(NUMBER+222);

        //定义一个引用数据类型的变量
        final Student STU=new Student("zhangsan",23);

        STU.setName("aa");
        STU.setAge(23);

        System.out.println(STU.getAge());
    }
}
