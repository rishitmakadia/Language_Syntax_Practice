package basics;

public class LRWeek2 {
    public static void main(String[] args) {
        System.out.println("Hello World!!!");
    }

    static class IntroToClass{
    //    int x = 5; # method needs to be non-static
        public static void main(String[] args) {
            int x = 5;
            System.out.println(x);
        }
    }

    static class OperatorInitiation{
        String str = "Hello";
        public static void main(String[] args) {
            OperatorInitiation obj = new OperatorInitiation();
            System.out.println(obj.str);
        }
    }

    static class Student{
        int id;
        String name;
        void insertRecord(int r, String n){
            id = r;
            name = n;
        }
        void displayInformation(){
            System.out.println(id + " " + name);
        }
    }
    static class InitiThroughReference{
        public static void main(String[] args) {
            Student s1 = new Student();
            s1.id = 101;
            s1.name = "Romeo";
            System.out.println(s1.id + " " + s1.name);
        }
    }
    static class InitiThroughMethod{
        public static void main(String[] args) {
            Student s1 = new Student();
            Student s2 = new Student();
            s1.insertRecord(121, "ABC");
            s2.insertRecord(122, "CBA");
            s1.displayInformation();
            s2.displayInformation();
//  s1 and s2 are stack memory and the info r and n for both are Heap Memory
        }
    }

    static class AnonymousObjects{
        void fact(int f){
            int fact = 1;
            for (int i=1; i<=f; i++){
                fact = fact*i;
            }
            System.out.println("Factorial: "+ fact);
        }
        public static void main(String[] args) {
            new AnonymousObjects().fact(5);
        }
    }

    static class Attribute{
        int x = 5;
        char a = 'A';
        public static void main(String[] args) {
            Attribute var = new Attribute();
            var.x = 554;
            System.out.println(var.x);
            System.out.println(var.a);
        }
    }
}

