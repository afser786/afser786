package easy;

public class ReverseString {

    public static void reverseString(String str){
        int length=str.length();
        for(int i=length-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }
    }

    static void main() {
        //ReverseString reverseString=new ReverseString();
        reverseString("hello");
    }
}
