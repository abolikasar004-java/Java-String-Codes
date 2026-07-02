import java.util.Arrays;

public class FirstWordUppercase {

    public static void firstWordToupper(String str){
        String[] words = str.split(" ");
        String str2 ="";
        for(String word : words){
            word = word.substring(0,1).toUpperCase() + word.substring(1);
            str2 =str2.concat(word + " ");
        }
        System.out.println(str2);
    }

    public static void main(String[] args) {
        String str ="hello this is java programming language";
        firstWordToupper(str);

    }
}
