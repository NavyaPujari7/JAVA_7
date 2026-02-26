// Alternating case string: read a string. use a stringbuilder to create a new string where the cse of the characters alternates(e.g.,IOWEr,UpPeR).The first character should be uppercase, the second character should be lowercase, and so on. Print the resulting string.


import java.util.*;
public class alternate{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String inputString = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < inputString.length(); i++) {
            char c = inputString.charAt(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }
        System.out.println("Alternating case string: " + sb.toString());
    }
}