import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatedChar {

    public static void firstNonRepeatedCharacter(String str){
        Map<Character,Integer> map = new LinkedHashMap<>();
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
        for(Map.Entry<Character,Integer> e: map.entrySet()){
            if(e.getValue() ==1){
                System.out.println(e.getKey());
                break;
            }
        }
//        for(char ch : map.keySet()){
//            if(map.get(ch) ==1){
//                System.out.println(ch);
//                break;
//            }
//        }
    }

    public static void main(String[] args) {
        String str ="apple banana";
        firstNonRepeatedCharacter(str);
    }
}
