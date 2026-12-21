import java.util.*;
public class Day66 {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String arr[]=s.trim().split("\\s+");
        StringBuilder sb=new StringBuilder();
        for (int i=arr.length-1;i>=0;i--) {
            sb.append(arr[i]);
            if(i>0){
                sb.append(" ");
            }
        }
        System.out.println(sb);
    }
}
