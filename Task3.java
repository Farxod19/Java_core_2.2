import java.util.Scanner;

public class Task3 {
    public static void main(String[] args){
        Scanner few=new Scanner(System.in);

        System.out.print("Son kiriting: ");
        int number = few.nextInt();

        String natija = evenOrOdd(number);
        System.out.println(natija);

    }

    public static String evenOrOdd(int number){
        if(number % 2 == 0){
            return "Juft";
        }else{
            return "Toq";
        }
    }

    // 4-misol 
    public static void methodFour(Scanner few){
        
    }


}
