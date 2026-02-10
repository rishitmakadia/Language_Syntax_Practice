import java.util.*;

public class Ch1 {
    public static void main(String args[]){

        //Average of values
        System.out.println("Enter the Marks: ");
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        System.out.println("Average is "+ (float)(a+b+c)/3);
    }
}

