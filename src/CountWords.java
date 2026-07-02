public class CountWords {

    public static void countWords(String str){
        String[] words = str.split(" ");
        int count =0;
        for(String word : words){
            count++;
        }
        System.out.println(count);
//        System.out.println("length = "+words.length);
    }

    public static void main(String[] args) {
        String str ="hello this is java programming language and this programm is about counting words in sentence";
        countWords(str);
    }
}
