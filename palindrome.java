public class palindrome {
    public static void main(String args[]){
        int num = 53750;
        int reverse = 0;
        int original = num;
        while(num > 0){
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num /= 10;
        }
        if(reverse == original){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
}
