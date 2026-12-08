public class sumdigits1 {
    public static void main(String[] args) {
        int n = 12321;
        String s = String.valueOf(n);
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            sum = sum + digit;
        }

        System.out.println("Sum of digits: " + sum);
    }
}