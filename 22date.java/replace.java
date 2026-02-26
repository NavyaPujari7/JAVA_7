// //replace substring: read a base string, atarget substring t replace, and  REPLACEMENT STRING.USE A STRINGBUILDER TO FING ALL OCCURANCES OF THE TARGET SUBSTRING AN REPLACE them with the replacement string.
// import java.util.*;
// public class replace{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the base string:");
//         String baseString = sc.nextLine();
//         System.out.println("Enter the target substring to replace:");
//         String targetSubstring = sc.nextLine();
//         System.out.println("Enter the replacement string:");
//         String replacementString = sc.nextLine();
//         StringBuilder sb = new StringBuilder(baseString);
//         int index = sb.indexOf(targetSubstring);
//         while (index != -1) {
//             sb.replace(index, index + targetSubstring.length(), replacementString);
//             index = sb.indexOf(targetSubstring, index + replacementString.length());
//         }
//         System.out.println("Modified string: " + sb.toString());
//     }
// }


import java.util.*;
public class replace{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "navyaaa";
        String sub = "yaaa";
        String re = "uuuu";
        StringBuilder sb = new StringBuilder(s);
        int index = sb.indexOf(sub);
        System.out.println(index);
        while (index != -1) {
            sb.replace(index, index + sub.length(), re);
            System.out.println(sb);
            index = sb.indexOf(sub, index + re.length());
            System.out.println(index);
        }
        System.out.println("Modified string: " + sb.toString());
    }
}