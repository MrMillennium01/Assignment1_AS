import lombok.Getter;
import lombok.ToString;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

@ToString
public class TextRange {
    @Getter
    private ArrayList<String> text = new ArrayList<>();
    @Getter
    private final int startIndex;
    @Getter
    private final int endIndex;

    /**
     * @param startIndex inclusive
     * @param endIndex inclusive
     */
    public TextRange(int startIndex, int endIndex, String textName) throws IOException {
        FileReader fileReader = new FileReader("books/" + textName + ".txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        for (int lineIndex = 1; lineIndex <= endIndex; lineIndex++){
            String line = bufferedReader.readLine();

            if (lineIndex >= startIndex){
                text.add(line);
            }
        }

        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    /**
     * Method overloading - default is mobyDickText.txt
     * @param startIndex inclusive
     * @param endIndex inclusive
     */
    public TextRange(int startIndex, int endIndex) throws IOException {
        FileReader fileReader = new FileReader("books/mobyDickText.txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        for (int lineIndex = 1; lineIndex <= endIndex; lineIndex++){
            String line = bufferedReader.readLine();

            if (lineIndex >= startIndex){
                text.add(line);
            }
        }

        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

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
    public ArrayList<String> getPart(int lowerBound, int upperBound){
        if (lowerBound > upperBound) return null;
        if (lowerBound < startIndex || upperBound > endIndex) return null;
        ArrayList<String> part = new ArrayList<>(this.text.subList(lowerBound-1, upperBound));
        return part;
    }

    public void normalize(){
        ArrayList<String> normalizedText = new ArrayList<>();
        for (String line : this.text){
            String lowerCaseLine = line.toLowerCase();
            String normalizedLine = lowerCaseLine.replaceAll("[^\\p{L}\\p{N} ]", "");
            normalizedText.add(normalizedLine);
        }
        this.text = normalizedText;
    }
}
