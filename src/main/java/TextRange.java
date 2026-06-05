import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import lombok.extern.java.Log;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log
@ToString
public class TextRange {
    @Getter
    private ArrayList<String> text = new ArrayList<>();

    private final int startIndex;
    private final int endIndex;
    @Getter
    private final String bookName;

    public TextRange(String textName) throws IOException {
        FileReader fileReader = new FileReader("books/" + textName + ".txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        String line = "";
        int endIndex = 1;

        while ((line = bufferedReader.readLine()) != null){
            text.add(line);
        }

        this.startIndex = 1;
        this.endIndex = endIndex;
        this.bookName = textName;
    }

    private TextRange(ArrayList<String> someText, int startIndex, int endIndex, String textName) throws IOException {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.bookName = textName;
        this.text = someText;
    }

    public TextRange(TextRange other){
        this.text = other.text;
        this.bookName = other.bookName;
        this.startIndex = other.startIndex;
        this.endIndex = other.endIndex;
    }

    // TODO: make more logs

    /**
     * @param lineIndex the line number, starting with 1
     */
    public String getLine(int lineIndex){
        if (lineIndex < startIndex || lineIndex > endIndex) return null;
        return this.text.get(lineIndex-1);
    }

    /**
     * returns a chunk of the text
     * @param lowerBound inclusive
     * @param upperBound inclusive
     */
    public TextRange getPart(int lowerBound, int upperBound) throws IOException {
        ArrayList<String> newText = new ArrayList<>(this.text.subList(lowerBound-1, upperBound));
        return new TextRange(newText, lowerBound, upperBound, this.bookName);
    }

    public void normalize(){
        ArrayList<String> normalizedText = new ArrayList<>();
        for (String line : this.text){
            String lowerCaseLine = line.toLowerCase();
            String normalizedLine = lowerCaseLine.replaceAll("[^\\p{L}\\p{N} ]", "");
            normalizedText.add(normalizedLine);
        }
        this.text = normalizedText;
        //log.info("part of text was normalized");
    }

    public ArrayList<String> filterLines(String... keyWords) throws IOException {
        ArrayList<String> filteredLines = this.text;

        for (String keyWord : keyWords){
            int i = -1;
            while (i < filteredLines.size()-1){
                i++;
                String line = filteredLines.get(i);
                if (line.contains(keyWord)) continue;
                filteredLines.remove(i);
                i--;
            }
        }

        return filteredLines;
    }


    public int howOften(String word){
        int count = 0;

        for (String line : this.text){
            count += line.split(word, -1).length - 1;
        }

        return count;
    }

    private HashMap<String, Integer> allHowOften(){
        HashMap<String, Integer> wordsCounter = new HashMap<>();

        for (String line : this.text){
            if (line.isBlank()) continue;
            String[] wordsPerLine = line.split(" ");
            for (String word : wordsPerLine){
                if (wordsCounter.containsKey(word)) wordsCounter.put(word, wordsCounter.get(word)+1);
                else wordsCounter.put(word, 1);
            }
        }

        return wordsCounter;
    }

    public List<Map.Entry<String, Integer>> sortedAllHowOften(int n){
        HashMap<String, Integer> wordCount = this.allHowOften();
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(wordCount.entrySet());
        entryList.sort((a, b) -> b.getValue() - a.getValue());

        return entryList.subList(0, n);
    }

    public String findMostFrequentNext(String word){
        HashMap<String, HashMap<String, Integer>> bigrams = new HashMap<>();

        for (String line : this.text) {
            if (line.isBlank()) continue;
            String[] words = line.split(" ");
            for (int i = 0; i < words.length - 1; i++) {  // stop one before the end
                String current = words[i];
                String next    = words[i + 1];

                // make sure the inner map exists
                bigrams.putIfAbsent(current, new HashMap<>());

                // increment count for the following word
                HashMap<String, Integer> followers = bigrams.get(current);
                followers.put(next, followers.getOrDefault(next, 0) + 1);
            }
        }

        HashMap<String, Integer> after = bigrams.get(word);
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(after.entrySet());
        entryList.sort((a, b) -> b.getValue() - a.getValue());

        return entryList.getFirst().getKey();
    }

    public void findLinesWithWord(String word){
        ArrayList<String> filteredText = new ArrayList<>();
        for (String line : this.text){
            if (line.contains(word)){
                filteredText.add(line);
            }
        }
        this.text = filteredText;
    }
}
