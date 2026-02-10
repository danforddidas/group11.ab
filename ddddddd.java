import java.util.Scanner;

import static java.lang.IO.print;

public class ddddddd {
    public static void main(String[] args) {
        Scanner m =new Scanner(System.in);
        System.out.println("1.add\n2.sub\n 3.multply\n 4.div\n");
        System.out.print("enter the operator  ");


        double a =m.nextDouble();
        System.out.println("enter the first number\n ");
        System.out.println("enter the second number\n ");
        double b =m.nextDouble();
        char operator = m.next().charAt(0);
        double num =calculate(a,b,operator);
        System.out.println(num);

    }
    static double calculate(double a,double b,char operator){
        Scanner in = new Scanner(System.in);
        int results=in.nextInt();
        switch (results){
            case 1:
                return a+b;
            case 2:
                return a-b;
            case 3:
                return a*b;
            case 4:
                if (b!=0){
                    return a/b;
                }

        }
        return results;
    }
}
