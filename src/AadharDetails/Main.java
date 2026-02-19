
package AadharDetails;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Aadhar aadhar = new Aadhar();

        Aadhar aadhar1 = new Aadhar(
                839292934932L,
                "Kashish Gupta",
                "Ram",
                "Nanak Nagar, Sigra, UP, India",
                8956382978L,
                LocalDate.of(1996, 6, 11)
        );
        Aadhar aadhar2 = new Aadhar(
                839292934935L,
                "Nishi Sharma",
                "Laxman",
                "ShivaNagar,Maharashtra, India",
                8956382989L,
                LocalDate.of(1998, 9, 10)
        );
        Aadhar aadhar3 = new Aadhar(
                839292934931L,
                "Nikita Singh",
                "Ramesh Singh",
                "Wadgaon Shei, Pune , Maharashtra, India",
                8956382949L,
                LocalDate.of(2009, 10, 12)
        );
        Aadhar aadhar4 = new Aadhar(
                839292934930L,
                "Anuj Gupta",
                "Ram Gupta",
                "Nanak Nagar, Sigra, UP, India",
                8956382949L,
                LocalDate.of(2002, 5, 12)
        );

        List<Aadhar> aadharList = new ArrayList<>();

        aadharList.add(aadhar1);
        aadharList.add(aadhar2);
        aadharList.add(aadhar3);
        aadharList.add(aadhar4);

        HashMap<Long,Aadhar> aadharHashMap = new HashMap<>();
        aadharHashMap.put(aadhar1.getAadharId(),aadhar1);
        aadharHashMap.put(aadhar2.getAadharId(),aadhar2);
        aadharHashMap.put(aadhar3.getAadharId(),aadhar3);
        aadharHashMap.put(aadhar4.getAadharId(),aadhar4);

//        for(long aadharid : aadharHashMap.keySet()){
//            System.out.println(aadharid + "  =  " + aadharHashMap.get(aadharid));
//        }

        System.out.println("Enter aadharId:");
        Scanner sc = new Scanner(System.in);
        long aId = sc.nextLong();

        if (String.valueOf(aId).length() != 12) {
            System.out.println("Invalid Aadhaar Number! It must be 12 digits.");
            sc.close();
            return;
        }

        if (aadharHashMap.containsKey(aId)) {

            System.out.println("Aadhaar Details Found:");
            System.out.println(aadharHashMap.get(aId));

        } else {
            System.out.println("Aadhaar not registered.");
        }




    }
}