//find perimeter of rectangle 

import java.util.*;
public class perimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length:");
        double length = sc.nextInt();
        double width = sc.nextInt();
        double perimeter = 2*(length+width);
        System.out.println("perimeter:"+perimeter);
    }
}