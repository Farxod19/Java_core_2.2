import java.util.Scanner;

public class Taks8 {    
    public static void main(String[] args){
        Scanner few=new Scanner(System.in);

        System.out.print("Son kiriting: ");
        int number = few.nextInt();

        String natijaTask8 = checkSign(number);
        System.out.println("Natija: " + natijaTask8);
    }

    public static String checkSign(int number){
        
        if(number == 0){
            return "Son nolga teng";
        }else if(number < 0){
            return "Manfiy son";
        }else {
            return "Musbat son";
        }
        
    }
}
