package basics;

import java.awt.*;
import java.util.Date;

public class MH {
    public static void main(String[] args) {
        int myAge = 35;
        int yourAge = myAge;
        myAge = 18;
        System.out.println(yourAge);
        System.out.println(myAge);
        boolean age = true;
        Date today = new Date();
        System.out.println(today);
        Point coord1 = new Point(5, 5);
        coord1.y = 4;
        System.out.println(coord1);
    }
}
