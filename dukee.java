public class dukee {
    public static void main (String[] args){
        int [] b ={12,34,56,78,90,67,56,33,4};
        int secondLargest = b[0];
        int largest = b[0];
        System.out.println("the given arrays is");
        for (int i = 0; i<b.length; i++){
            System.out.println(b[i]+"t");
        }
        for (int i = 0; i<b.length; i++){
            if (b[i]>largest){
                largest =secondLargest;
                largest =b[i];
            } else if (b[i]>secondLargest) {
                secondLargest =b[i];
            }
        }
        System.out.println("the second number is "+secondLargest);
    }
}
