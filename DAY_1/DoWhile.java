public class DoWhile {
    public static void main(String[] args) {

        //using do while nested loop
        int i=1;
        do{
            int j=1;
            do{
                System.out.println(j + " " + "sohial aman");
                j++;
            }
            while(j<=5);
            System.out.println();
            i++;
        }
        while (i<5);
    }
}