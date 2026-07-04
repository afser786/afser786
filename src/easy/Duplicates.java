package easy;

import java.util.HashSet;
import java.util.Set;

public class Duplicates {
    static void main() {
        int[] arr={1,2,3,4,5,6,7,8,9,9,8,6,5,4,3};

        Set<Integer>set= new HashSet<>();
        Set<Integer>duplicates=new HashSet<>();;
        for(int num:arr){
            if(!set.add(num)){
                duplicates.add(num);
         }
            }
        //System.out.println(set); Afser Hussain
        System.out.println(duplicates);

    }
}
