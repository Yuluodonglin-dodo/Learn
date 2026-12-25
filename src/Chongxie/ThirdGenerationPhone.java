package Chongxie;

public class ThirdGenerationPhone extends SecondGernerationPhone{
    //Alt+insert=重写override
    @Override//此注解写给虚拟机查看用来检索重写是否正确
    public void call() {
        System.out.println("开启视频");
        System.out.println("利用手机打电话");

    }
}
