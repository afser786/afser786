package easy;

import java.util.Arrays;

public class MoveZeroes {
    static void main() {
        int[] arr={1,0,7,0,8,9,0,7,0};
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[index]=arr[i];
                index++;
            }
        }
        while(index<arr.length){
            arr[index]=0;
            index++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
