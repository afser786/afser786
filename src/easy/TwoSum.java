package easy;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    static void main() {
        int[] arr={1,2,3,4,5,6,7};
        int target=6;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int complement=target-arr[i];
            if(map.containsKey(complement)){
                System.out.println("Indices: "+ map.get(complement) + ", " + i);
            }
            map.put(arr[i],i);
        }
    }
}
