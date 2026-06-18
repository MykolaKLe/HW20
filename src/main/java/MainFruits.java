import java.io.*;
import java.util.*;

public class MainFruits {
    public static void main(String[] args) {
        TreeSet<String> fruits = new TreeSet<>();
        fillFruitsSet(fruits);
        printFruitsSet(fruits);
        String home = System.getProperty("user.home");

        String folderPath = home + File.separator + "Fruits";
        String fileName = "myFavoriteFruits.txt";
        writeListToFile(fruits);
//        readFruitsFromFile(fruits);
    }



    private static void writeListToFile(TreeSet<String> fruits) {
        String home = System.getProperty("user.home");
        String folderPath = home + File.separator + "Fruits";
        File fld = new File(folderPath);
        if (fld.exists() == false)
            fld.mkdirs();
        String filePath = folderPath + File.separator + "myFavoriteFruits.txt";
        File fl = new File(filePath);
        try {
            if (fl.exists() == false)
                fl.createNewFile();
            FileWriter fw = new FileWriter(fl);
            BufferedWriter bw = new BufferedWriter(fw);
            for (String fruit : fruits) {
                bw.write(fruit);
                bw.newLine();
            }
            bw.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }


    }
//    private static void readFruitsFromFile(TreeSet<String> fruits) {
//        String home = System.getProperty("user.home");
//
//    }



    private static void printFruitsSet(TreeSet<String> fruits) {
        for (String f: fruits) {
            System.out.println(f);
        }
        System.out.println("**************************");
    }

    private static void fillFruitsSet(TreeSet<String> fruits) {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        while (true) {
            try{
                System.out.println("Please enter fruits title: ");
                String title = br.readLine();
                String f = new String(title);
                fruits.add(f);
                System.out.println("add another fruit? yes/no: ");
                String answer = br.readLine();
                if (answer.equalsIgnoreCase("no"))
                    break;

            }catch (Exception e){
                System.out.println(e.getMessage());
            }



        }
    }
}
