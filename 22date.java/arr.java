import java.util.*;
public class arr{
    int size = sc.nextInt();
    sc.nextLine();
    StringBuilder sb = new StringBuilder();
    for(int i=0;i<size;i++){
        String s = sc.nextLine();
        if(i<size-1){
            sb.append(s).append(" ");
        }else{
            sb.append(s);
    }
    System.out.println(sb.toString());
}