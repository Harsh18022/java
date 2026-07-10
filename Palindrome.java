public class Palindrome{
    public static void main( String[] args){
        String str = "madam";
        int st=0;
        int end=str.length()-1;
        while(st<end){
            if(str.charAt(st)==str.charAt(end)){
                st++;
                end--;
            }else{
                System.out.println("Not a palindrome");
                return;
            }
        }
        System.out.println("Is a palindrome");
    }
}