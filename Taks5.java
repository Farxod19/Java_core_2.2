import java.util.Scanner;

public class Taks5 {
    public static void main(String[] args){
        Scanner few=new Scanner(System.in);
        System.out.print("Bahoni kiriting: ");
        int grade = few.nextInt();
        String natijaTask5 = gradeToTaxe(grade);

        System.out.println("Natija: " + natijaTask5);

    }

    public static String gradeToTaxe(int grade){
        String Baho;
        
            switch(grade){
            case 1: Baho = "Juda yomon"; break;
            case 2: Baho = "Yomon"; break;
            case 3: Baho = "Qoniqarli"; break;
            case 4: Baho = "Yaxshi"; break;
            case 5: Baho = "A'lo"; break;
            default: Baho = "Noto'g'ri baho"; break;
        }
        return Baho;
    }
}
