import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

    public static void removeDuplicates(String str){
        Set<Character> set = new LinkedHashSet<>();
        for(char ch : str.toCharArray()){
            set.add(ch);
        }
        System.out.println(set);
    }


    public static void main(String[] args) {
        String str ="hello world this is java programming";
        removeDuplicates(str);
    }
}
