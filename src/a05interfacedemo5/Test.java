package a05interfacedemo5;

public class Test {
    public static void main(String[] args) {
        BasketballSporter bs = new BasketballSporter("科比", 32);
        System.out.println(bs.getName()+","+bs.getAge());
        bs.study();

        BasketballCoach bc = new BasketballCoach("朵朵", 19);
        System.out.println(bc.getName()+","+bc.getAge());
        bc.teach();

        TableTenniesSporter ts = new TableTenniesSporter("张继科", 30);
        System.out.println(ts.getName()+","+ts.getAge());
        ts.study();
        ts.speakEnglish();
        
        TableTenniesCoach tc = new TableTenniesCoach("刘国梁", 40);
        System.out.println(tc.getName()+","+tc.getAge());
        tc.teach();
        tc.speakEnglish();
    }
}
