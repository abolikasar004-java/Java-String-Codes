public class PalindromeString {

    public static void palindromeStr(String str){
        StringBuffer sb = new StringBuffer(str);
        sb.reverse();
        if(sb.toString().equals(str)){
            System.out.println("palindrome");
        }else {
            System.out.println("not palindrome");
        }
    }

    public static void main(String[] args) {
        String str ="madam";
        palindromeStr(str);
    }
}
