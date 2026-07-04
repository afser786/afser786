package easy;

public class SubString {

    public static void printSub(String str){
        int length=str.length();
        for(int i=0;i<length;i++){
            StringBuilder sb= new StringBuilder();
            for(int j=i;j<length;j++){
                sb.append(str.charAt(j));
                System.out.println(sb);
            }
        }
    }

    static void main() {
        printSub("abc");
    }
}
