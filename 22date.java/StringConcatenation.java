
//efficient string concatenation:read an integer N.use a Stringbuilder to concatenate numbers from 1 to N in a loop.compare this with using the + operator for string concatenation in terms of time taken for large values of N.
import java.util.*;
public class StringConcatenation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer N:");
        int N = sc.nextInt();
        // Using StringBuilder
        long startTime = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            sb.append(i);
        }
        String resultWithBuilder = sb.toString();
        long endTime = System.nanoTime();
        long durationWithBuilder = endTime - startTime;
        System.out.println("Time taken with StringBuilder: " + durationWithBuilder + " nanoseconds");
        // Using + operator
        startTime = System.nanoTime();
        String resultWithPlus = "";
        for (int i = 1; i <= N; i++) {
            resultWithPlus += i;
        }
        endTime = System.nanoTime();
        long durationWithPlus = endTime - startTime;
        System.out.println("Time taken with + operator: " + durationWithPlus + " nanoseconds");
    }
}
