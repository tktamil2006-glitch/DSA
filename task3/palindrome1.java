public class palindrome1 {
    public static void main(String[] args) {
        int n = 125;
        String s = String.valueOf(n);
        String rev = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            rev = rev+s.charAt(i);
        }

        System.out.println(s.equals(rev) ? "Palindrome" : "Not Palindrome");
    }
}
