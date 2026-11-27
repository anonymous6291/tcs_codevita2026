package tcs;

import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        FileInputStream fis = new FileInputStream("./test_case.txt");
        StringBuilder sb = new StringBuilder();
        int v;

        while((v = fis.read()) != -1) {
            sb.append((char) v);
        }
        String input = sb.toString();
        int questionNumber = 2;


        switch (questionNumber) {
            case 1:
                tcs.question1.Main.test(input);
                break;
            case 2:
                tcs.question2.Main.test(input);
                break;
            case 3:
                tcs.question3.Main.test(input);
                break;
            case 4:
                tcs.question4.Main.test(input);
                break;
            case 5:
                tcs.question5.Main.test(input);
                break;
            case 6:
                tcs.question6.Main.test(input);
                break;
            default:
                System.out.println("Invalid question number.");
        }
    }
}
