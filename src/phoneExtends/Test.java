package phoneExtends;

public class Test {
    public static void main(String[] args) {
        Android a=new Android();
        apple b=new apple();
        Computer c=new Computer();

        a.brands="HUAWEI";
        a.price=5999.9;
        System.out.println("品牌为："+a.brands+"价值"+a.price);
        a.nfc();
        a.call();
        a.email();

        b.brands="iphone 18promax";
        b.price=10999;
        System.out.println("品牌为："+b.brands+"价值"+b.price);
        b.call();
        b.email();

        c.brands="Lenovo";
        c.price=13999;
        System.out.println("品牌为："+c.brands+"价值"+c.price);
        c.biancheng();
    }
}
