
import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        System.out.println("enter the marks of your 5 subjects");
        Scanner s = new Scanner(System.in);
        System.out.println("enter the marks of physics");
        float a = s.nextInt();
        System.out.println("enter the marks of maths");
        float b= s.nextInt();
        System.out.println("enter the marks of english");
        float c = s.nextInt();
        System.out.println("enter the marks of hindi");
        float d = s.nextInt();
        System.out.println(" enter the marks of chemistry");
        float e = s.nextInt();
        float percentage = (a+b+c+d+e)/5;
        System.out.println("the percentage of these numbers are ");
        System.out.println(percentage);

    }
}