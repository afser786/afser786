package easy;

public class Strings {
    static void main() {
        String str="Shubham";
        str.concat("Afser");
        System.out.println(str);
        String str1="Shubham";
        String Str3= new String("Shubham");
        System.out.println(str==str1); //true
        System.out.println(str==Str3); //false
        System.out.println(str1.equals(Str3)); //true
    }
}
