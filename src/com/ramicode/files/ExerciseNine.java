package com.ramicode.files;

import java.io.*;
import java.util.Scanner;

public class ExerciseNine {
    public static void main(String[] args) {
        String data = """
    id,first_name,last_name,email,gender
    1,Fanchette,Williamson,fwilliamson0@github.com,F
    2,Aleksandr,Matts,amatts1@webs.com,M
    3,Maurie,Cordero,mcordero2@google.co.jp,M
    4,Donnajean,Crowson,dcrowson3@google.com.hk,F
    5,Ricardo,Gofton,rgofton4@nytimes.com,M
    6,Gabie,Tregenna,gtregenna5@guardian.co.uk,F
    7,Marjorie,Blumsom,mblumsom6@joomla.org,F
    8,Lester,Huyghe,lhuyghe7@jugem.jp,M
    9,Merrily,Stangoe,mstangoe8@tiny.cc,F
    10,Reider,Karel,rkarel9@github.io,M
    11,Dory,Jolliff,djolliffa@wufoo.com,F
    12,Homerus,Averay,haverayb@skyrock.com,M
    13,Alyda,Muglestone,amuglestonec@is.gd,F
    14,Pinchas,Louca,ploucad@google.es,M
    15,Cherin,Eltringham,celtringhame@parallels.com,F
    16,Mufi,Rothert,mrothertf@dropbox.com,F
    17,Jordana,Everex,jeverexg@ucla.edu,F
    18,Belle,Rother,brotherh@auda.org.au,F
    19,Clevie,Sifflett,csiffletti@furl.net,M
    20,Gretchen,Abell,gabellj@1688.com,F
""";
        /*
        create a file with named data.csv under src with and
        write some code to add the contents of the following string to the file.
         */
        File file = new File("src/data.csv");
        try{
            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);
            pw.write(data);
            pw.flush();
            pw.close();
            //Read back out the contents of the file stored under src/data.csv
            Scanner sc = new Scanner(file);
            StringBuilder sb = new StringBuilder();
            while (sc.hasNext()) {
                sb.append(sc.nextLine()).append("\n");
            }
            System.out.println(sb);
            sc.close();
            //Print each line from src/data.csv
            System.out.println("Printing each line...");
            sc = new Scanner(file);
            while (sc.hasNext()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
            System.out.println();
            //Print each line from src/data.csv skipping the header.
            sc = new Scanner(file);
            System.out.println("skipping the header line...");
            sc.nextLine();
            while (sc.hasNext()) {
                System.out.println(sc.nextLine());
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("File is not found!");
        }
        catch (IOException e)  {
            System.out.println("Something is wrong with the file provided : " + e.getMessage());
        }
    }
}
