package a05interfacedemo5;

public class TableTenniesCoach extends Coach implements English{

    public TableTenniesCoach() {
    }

    public TableTenniesCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach() {
        System.out.println("乒乓球教练在教乒乓球");
    }

    @Override
    public void speakEnglish() {
        System.out.println("乒乓球教练在说英语");

    }
}
