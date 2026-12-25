package a05interfacedemo5;

public class TableTenniesSporter extends Sporter implements English{

    public TableTenniesSporter() {
    }

    public TableTenniesSporter(String name, int age) {
        super(name, age);
    }

    @Override
    public void speakEnglish() {
        System.out.println("乒乓球运动员在说英语");
    }

    @Override
    public void study() {
        System.out.println("乒乓球运动员在学习如何打乒乓球");

    }
}
