import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Task1{
    public static void main(String[] args){
        Scanner few=new Scanner(System.in);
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
}
