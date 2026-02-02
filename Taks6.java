import java.util.Scanner;

public class Taks6 {
    public static void main(String[] args){
        Scanner few=new Scanner(System.in);

        System.out.print("Oy raqamini kiriting: ");
        int month=few.nextInt();

        String natijaTask6 = monthToSeason(month);
        System.out.println("Fasl nomi: " + natijaTask6); 
    }

    public static String monthToSeason(int month){
        String fasl;
        switch(month){
            case 1: fasl = "Qish"; break;
            case 2: fasl = "Qish"; break;
            case 3: fasl = "Bahor"; break;
            case 4: fasl = "Bahor"; break;
            case 5: fasl = "Bahor"; break;
            case 6: fasl = "Yoz"; break;
            case 7: fasl = "Yoz"; break;
            case 8: fasl = "Yoz"; break;
            case 9: fasl = "Kuz"; break;
            case 10: fasl = "Kuz"; break;
            case 11: fasl = "Kuz"; break;
            case 12: fasl = "Qish"; break;
            default: fasl = "Noto'g'ri oy raqami"; break;
        }
        return fasl;
    }
}
