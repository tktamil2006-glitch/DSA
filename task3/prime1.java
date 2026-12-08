public class prime1{
    public static void main(String[] args) {
        int n = 13;
        boolean prime = true;
        if(n<1){
           prime = false;
        }
        for (int i = 2; i <n; i++) {
            if (n % i == 0) {
                prime = false;
                break;
            }
        }
         System.out.println(prime ? "Prime" : "Not Prime");

        
    }
}