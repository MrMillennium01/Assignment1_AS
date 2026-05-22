import lombok.extern.java.Log;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

@Log
public class Analysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        scanner.close();
    }

    public static TextRange start(Scanner scanner) throws IOException {
        System.out.println("Welcome to book analyser! Which text do you want to analyse?");
        String bookName = scanner.nextLine();

        TextRange textRange = new TextRange(bookName);
        System.out.println("Text ready!");
        log.info("Started");

        return textRange;
    }

    public static TextRange filter(Scanner scanner, TextRange text) throws IOException {
        System.out.println("2 Options to filter for (type in 1 or 2):\n" +
                "1. filter for lines\n" +
                "2. filter for words in lines");
        int method = scanner.nextInt();
        if (method==1){
            System.out.println("Please type in the start line:");
            int startLine = scanner.nextInt();
            System.out.println("Please type in the end line:");
            int endLine = scanner.nextInt();

            return text.getPart(startLine, endLine);
        }
        else if (method==2){
            // TODO: make this
        }
    }
}
