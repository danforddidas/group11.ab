public class eda {
    public static void main(String[] args) {
        int [] x={1,67,89,23,45,900,2};
        int max = x[0];
        for (int i=1; i<x.length; i++){
            if (x[i]>max){
                max =x[i];
            }
        }
        System.out.println("the given arrays is ");
        for (int i=0; i<x.length; i++){
            System.out.println(x[i]);
        }
        System.out.println("the max number in Arrays is\t"+max);
    }
}
