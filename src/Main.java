import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input1 = new Scanner(System.in);
        System.out.println("1-ci ededi daxil edin:");
        double a = input1.nextInt();
        Scanner input2 = new Scanner(System.in);
        System.out.println("2-ci ededi daxil edin:");
        double b = input2.nextInt();
        Scanner input3 = new Scanner(System.in);
        System.out.println("3-ci ededi daxil edin:");
        double c = input3.nextInt();
       double edediorta = (a+b+c)/3;
        System.out.println("Ededi orta = "+edediorta);
    }
}