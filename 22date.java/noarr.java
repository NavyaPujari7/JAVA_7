import java.util.*;
public class noarr{
    public static void main(String[] args) {
        int size = sc.nextInt();
        sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<size;i++){
            arr[i]=sc.nextLine();
            if(i<size-1){
                sb.append(arr[i]+",");
                else
                    sb.append(arr[i]);
            }
            System.out.println(sb.toString());
        }
    }
}