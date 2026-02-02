import java.util.Scanner; 

public class Taks7 {
    public static void main(String[] args){
        Scanner few=new Scanner(System.in);

        System.out.print("Natijani kiriting: ");
        int percent = few.nextInt();

        String natijaTask7 = evaluateGrade(percent);
        System.out.println("Baho natijasi: " + natijaTask7);
    }

    public static String evaluateGrade(int percent){

        if(percent < 0 || percent > 100){
            return "Noto'g'ri foiz";
        }
        else if(percent <= 49){
            return "Imtihondan o‘tmadi";
        }
        else if(percent <= 69){
            return "Qoniqarli";
        }
        else if(percent <= 89){
            return "Yaxshi";
        }
        else {
            return "Alo";
        }

    }
}
