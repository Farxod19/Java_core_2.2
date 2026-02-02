import java.util.Scanner;

public class Taks4 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);
        System.out.print("Son kiriting: ");

        int limit = few.nextInt();

        String natijaTaks4 = fibonacci(limit);
        if (natijaTaks4.isEmpty()) {
            System.out.println("Musbat son kiriting!");
        } else {
            System.out.println("Fibanachi sonlari: " + natijaTaks4);
        }
        few.close();
    }

    public static String fibonacci(int limit) {
        if (limit <= 0) {
            return ""; 
        }

        long first = 0;
        long second = 1;
        
        StringBuilder result = new StringBuilder();

        while (first <= limit) {
            result.append(first).append(" ");

            long next = first + second;
            first = second;
            second = next;
        }

        return result.toString().trim();
    }
}