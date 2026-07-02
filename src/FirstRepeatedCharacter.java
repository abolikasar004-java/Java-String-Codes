import java.util.LinkedHashSet;
import java.util.Set;

public class FirstRepeatedCharacter {

    public static void firstRepeatedChar(String str){
        Set<Character> set = new LinkedHashSet<>();
        for(char ch : str.toCharArray()){
            if(set.contains(ch)){
                System.out.println(ch);
                return;
            }
            else {
                set.add(ch);
            }
        }
    }

    public static void main(String[] args) {
        String str ="aple banana";
        firstRepeatedChar(str);
    }
}
