public class ddy {
    public static void main(String[] args) {
        int num=0,i=0;
        System.out.println("prime numbers from 1to 100");
        for ( i = 0; i<100; i++){
            int counter = 0;
            for (num = i; num>=1;num--){
                if (i%num==0){
                    counter =counter+1;
                }

            }
            if (counter==2){
                System.out.println(i+"");
            }
        }
    }
}
