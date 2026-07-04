package easy;

public class SecondLargest {

    static void main() {
        int[] arr={1,2,3,4,5,6,7,8,9};
        int first= Integer.MIN_VALUE, second= Integer.MIN_VALUE;
        for( int num : arr) {
            if(num > first){
                second=first;
                first=num;
            } else if(num > second && num !=first){
                second= num;
            }
        }
        System.out.println(second);
    }
}
