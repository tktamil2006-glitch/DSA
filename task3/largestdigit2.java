public class largestdigit2 {
    public static void main(String[] args) {
        int n = 5832;
        int temp = n;
        int largest = 0;

        while (temp > 0) {
            int digit = temp % 10;

            if (digit > largest) {
                largest = digit;
            }

            temp = temp / 10;
        }

        System.out.println("Largest digit: " + largest);
    }
}