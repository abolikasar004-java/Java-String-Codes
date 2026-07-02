public class CountVowelsConsonants {

    public static void countVowelsAndConsonants(String str){
        int vowelsCount=0 , consonantCount=0;
        for(char ch :str.toCharArray()){
            if("aeiou".indexOf(ch) != -1){
                vowelsCount++;
            }
            else {
                consonantCount++;
            }
        }
        System.out.println("count of vowels = "+vowelsCount);
        System.out.println("count of consonants = "+consonantCount);
    }

    public static void main(String[] args) {
        String str = "hello world";
        countVowelsAndConsonants(str);
    }
}
