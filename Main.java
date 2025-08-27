import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {

        System.out.println("hello world");

        System.out.println("main types of variables:");
        int a = 10;
        int b = -2000;
        float c = 20.37f;
        double d = 33.33;
        boolean e = true;
        char f = 'f';
        System.out.println("1. " + a + ",  2. " + b + ",  3. " + c + ",  4. " + d + ",  5. " + e + ",  6. " + f);

        System.out.println("list system 'String':");
        String animalList = "1.cat\n2.dog\n3.elephant\n4.raccoon";
        System.out.println(animalList);

        System.out.println("list using class 'ArrayList':");
        List<String> seaanimalsList = new ArrayList<>();
        seaanimalsList.add("whale");
        seaanimalsList.add("shark");
        seaanimalsList.add("fish");
        seaanimalsList.add("cat");
        System.out.println(seaanimalsList);

        System.out.println("let's fix the extra element:");
        String extraElement = seaanimalsList.get(3);
        seaanimalsList.set(3, "stingray");
        String newElement = seaanimalsList.get(3);
        System.out.println( "was: " + extraElement + " became: " + newElement);
        System.out.println(seaanimalsList);





    }
}
