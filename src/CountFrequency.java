import java.util.HashMap;
import java.util.Map;

public class CountFrequency {

    public static void countfrequency(String str){
        Map<Character,Integer> map = new HashMap<>();
        int count ;
        for(char ch: str.toCharArray()){
            if(map.containsKey(ch)){
                count = map.get(ch);
                map.put(ch,++count);
            }
            else {
                map.put(ch,1);
            }
        }
        System.out.println(map);
    }


    public static void main(String[] args) {
        String str ="hello world";
        countfrequency(str);
    }
}
