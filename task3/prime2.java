public class prime2 {
    public static void main(String[] args) {
        int n = 12;
        boolean prime = true;

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                prime = false;
            }
        }

        System.out.println(prime ? "Prime" : "Not Prime");
    }
}

