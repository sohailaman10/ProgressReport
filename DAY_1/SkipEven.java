public class SkipEven {
    public static void main(String[] args){
        for(int i=1;i<=20;i++) {
            //for Skip even Numbers
            if(i%2 == 0){
                continue;
            }
            System.out.println(i);
        }
    }
}
