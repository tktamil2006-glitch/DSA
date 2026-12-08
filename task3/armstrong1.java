public class armstrong1 {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int digits = String.valueOf(n).length();
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;

            for (int j = 0; j < digits; j++) {
                power = power * digit;
            }

            sum = sum + power;
            temp = temp / 10;
        }

        System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
    }
}