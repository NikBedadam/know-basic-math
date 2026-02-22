import java.util.*;
public class divisors {
    public static void main(String args[]){
        List<Integer> res = new ArrayList<>();
        int n = 123;
        for(int i=1;i<=n;i++){
            if(n % i == 0){
                res.add(i);
            }
        }
        System.out.println(res);
    }
}
