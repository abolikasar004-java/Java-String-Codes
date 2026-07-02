import java.util.Arrays;

public class AnagramStrings {

    public static void anagramStr(String str, String str2){
        char[] arr1 = str.toCharArray();
        char[] arr2 =str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2)){
            System.out.println("Anagram");
        }else{
            System.out.println("not anagram");
        }
    }

    public static void main(String[] args) {
        String str ="listen";
        String str2 ="silent";

        anagramStr(str,str2);
    }
}
