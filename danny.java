import java.util.Scanner;

public class danny {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);
        int score = m.nextInt();
        String dc=m.nextLine();
        String z = getGrade(score,dc);

        System.out.println(z);
    }


    static String getGrade( int score ,String dc){
            if (score >70) {
                return "A";
            } else if (score >60) {
                return "B";
            } else if (score >50) {
                return "C";

            } else if (score >40) {
                return "D";

            } else
                return "F";


        }

}
