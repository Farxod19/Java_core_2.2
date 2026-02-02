import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class TaskAll {
    public static void main(String[] args){
        Scanner kiritish=new Scanner(System.in);

        methodOne(kiritish);
        methodTwo(kiritish);
        methodThere(kiritish);
        methodFour(kiritish);
        methodFive(kiritish);
        methodSix(kiritish);
        methodSeven(kiritish);
        methodEight(kiritish);
    } 

    // 1-misol
    public static void methodOne(Scanner few){
        System.out.println("---- 1-misol ----");

        System.out.print("Son kitiring: ");

            int ntask1=few.nextInt();
            List<String> table=multiplicationTable(ntask1);
            for (String row : table) {
            System.out.println(row);
        }
    }      
    public static List<String> multiplicationTable(int ntask1){
        List<String> list=new ArrayList();

        if(ntask1<=0){
            list.add("Musbat son kiriting!");
            return list;
        }else{
            for(int i=1; i<=10; i++){
                int Stask1=ntask1*i;
                list.add(ntask1 + "x" + i + "=" + Stask1);
            }
        }
        return list;
    }

    // 2-misol
    public static void methodTwo(Scanner few){
        System.out.println("---- 2-misol ----");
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

    // 3-misol
    public static void methodThere(Scanner few){
        System.out.println("---- 3-misol ----");
        System.out.print("Son kiriting: ");
        int number=few.nextInt();
        
        String natija = evenOrOdd(number);
        System.out.println(natija);
    }

    public static String evenOrOdd(int number){
        if(number % 2 == 0){
            return "Juft son";
        }else{
            return "Toq son";
        }

    }
    
    // 4-misol
    public static void methodFour(Scanner few){
        System.out.println("---- 4-misol ----");
        System.out.print("Son kiriting: ");

        int limit = few.nextInt();

        String natijaTaks4 = fibonacci(limit);
        if (natijaTaks4.isEmpty()) {
            System.out.println("Musbat son kiriting!");
        } else {
            System.out.println("Fibanachi sonlari: " + natijaTaks4);
        }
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

    // 5-misol
    public static void methodFive(Scanner few){
        System.out.println("---- 5-misol ----");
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

    // 6-misol
    public static void methodSix(Scanner few){
        System.out.println("---- 6-misol ----");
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


    // 7-misol
    public static void methodSeven(Scanner few){
        System.out.println("---- 7-misol ----");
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
            return "Imtihondan o'tmadi";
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

    // 8-misol
    public static void methodEight(Scanner few){
        System.out.println("---- 8-misol ----");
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
