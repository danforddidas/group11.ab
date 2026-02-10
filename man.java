public class man {
    public static void main(String[] args) {
        int[] x = {1, 23, 45, 66, 0, 34,};
        int max = x[0];
        int secondNumber = x[0];

        System.out.println("the arrays numbrs is");
        for (int i = 0; i < x.length; i++) {
            System.out.println(x[i]);
        }for (int i=0; i<x.length; i++){
            if (x[i]>max){
                max =x[i];
            } else if (x[i]>secondNumber) {
                secondNumber =x[i];

            }
        }
        System.out.println("the Arrays number which is second one is "+secondNumber);
    }

}
