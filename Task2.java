import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);
        System.out.print("Son kiriting: ");

        int numTask2 = few.nextInt();
        int result = reverseNumber(numTask2);

        System.out.println("Natija: " + result);
    }

    public static int reverseNumber(int num){
        int reversed = 0;
        while(num!=0){
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num/10;
        }
        return reversed;
    }
}