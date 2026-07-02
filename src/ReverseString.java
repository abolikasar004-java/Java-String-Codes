import java.util.Arrays;

public class ReverseString {

    public static void reverseString(String str){
        if(str.length() == 0){
            System.out.println("empty string");
        }
        char[] arr =str.toCharArray();
        int len = arr.length;
        for(int i =0 ; i < len/2;i++){
            char temp = arr[i];
            arr[i] = arr[len-1-i];
            arr[len-i-1] = temp;
        }
        String rev = new String(arr);
        System.out.println(rev);
    }


    public static void main(String[] args) {
        String str = "hello world";
        reverseString(str);
    }
}
