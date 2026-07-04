package easy;

public class Palindrome {
    static void main() {
        String str="madam";
        System.out.println(str.equals(new StringBuilder(str).reverse().toString()));
    }
}
