import lombok.extern.java.Log;

import java.io.IOException;
import java.util.Scanner;

@Log
public class Analysis {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        TextRange textRange = start(scanner);
        TextRange filteredTextRange = new TextRange(textRange); // deep copy

        while (true) {
            filteredTextRange = filter(scanner, filteredTextRange);

            System.out.println("Do you want to see your result? (Y/n)");
            String result = scanner.nextLine().toLowerCase();
            if (result.equals("y")) seeResults(scanner, filteredTextRange);

            System.out.println("Do you want to further analyse this text? (Y/n)");
            String analyse = scanner.nextLine().toLowerCase();
            if (analyse.equals("n")) break;

            System.out.println("Do you want to reset your current filters? (Y/n)");
            String reset = scanner.nextLine().toLowerCase();
            if (reset.equals("y")) filteredTextRange = new TextRange(textRange);

            log.info("analysis done - " + analyse + ". method done");
        }

        System.out.println("Thank your for using book analyser! Have a good day :)");

        scanner.close();
        log.info("finished");
    }

    public static TextRange start(Scanner scanner) throws IOException {
        System.out.println("Welcome to book analyser! Which text do you want to analyse? (available: mobyDickText)");
        String bookName = scanner.nextLine();

        TextRange textRange = new TextRange(bookName);
        System.out.println("Text ready!");
        log.info("Started");

        return textRange;
    }

    public static TextRange filter(Scanner scanner, TextRange text) throws IOException {
        System.out.println("2 Options to change (1 / 2 / 3):\n" +
                "1. filter for lines\n" +
                "2. filter for words in lines\n" +
                "3. normalize text");
        int method = scanner.nextInt();
        scanner.nextLine();
        while (method != 1 && method != 2 && method != 3){
            System.out.println("Please input a valid number (1 / 2 / 3):");
            method = scanner.nextInt();
            scanner.nextLine();
        }

        if (method == 1) {
            System.out.println("Please type in the start line: ");
            int startLine = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Please type in the end line: ");
            int endLine = scanner.nextInt();
            scanner.nextLine();

            return text.getPart(startLine, endLine);
        }
        else if (method == 2){
            System.out.println("Please type in word to sort for:");
            String wordToFilter = scanner.nextLine();
            text.findLinesWithWord(wordToFilter);

            return text;
        }

        text.normalize();
        return text;
    }

    public static void seeResults(Scanner scanner, TextRange text){
        System.out.println("How do you want them?\n" +
                "1. As a whole text\n" +
                "2. Only number of lines\n" +
                "3. Number of a certain word in this text\n" +
                "4. Most frequent word\n" +
                "5. Most frequent word that follows a particular word");

        int method = scanner.nextInt();
        scanner.nextLine();
        while (method < 1 || method > 5){
            System.out.println("Please input a valid number (1 / 2 / 3 / 4 / 5):");
            method = scanner.nextInt();
            scanner.nextLine();
        }

        switch (method){
            case 1:
                System.out.println(text.toString());
                break;
            case 2:
                System.out.println(text.getText().size());
                break;
            case 3:
                System.out.println("Which word do you want to check for?");
                String word = scanner.nextLine();
                System.out.println(text.howOften(word));
                break;
            case 4:
                System.out.println(text.sortedAllHowOften(1).getFirst());
                break;
            default:
                System.out.println("Which word do you want to check for?");
                String nextWord = scanner.nextLine();
                System.out.println(text.findMostFrequentNext(nextWord));
                break;
        }
    }
}
