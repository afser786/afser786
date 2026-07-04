package easy;

import java.util.Arrays;

public class Anagrams {

    public static boolean printAna(String str, String strs){
        char[] c=str.toCharArray();
        char[] c1=strs.toCharArray();
        Arrays.sort(c);
        Arrays.sort(c1);
        //System.out.println(c.equals(c1));
      return   Arrays.equals(c,c1);
    }

    static void main() {
        System.out.println(printAna("madam","madam"));
    }

}
