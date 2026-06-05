import com.sun.tools.javac.Main;
import lombok.extern.java.Log;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@Log
public class TestTextRange {
    private TextRange text;

    @BeforeEach
    void init() throws IOException {
        text = new TextRange("mobyDickText");
    }

    @Test
    @DisplayName("Getting 1 line - Correct use case")
    void testGetLine1() {
        assertEquals("*** START OF THE PROJECT GUTENBERG EBOOK 2701 ***", this.text.getLine(1));
    }

    @Test
    @DisplayName("Getting 1 line - Incorrect use case (Index out of bounds)")
    void testGetLine2() {
        assertNull(this.text.getLine(2574678));
    }

    @Test
    @DisplayName("Getting a part of the text - correct use case")
    void testGetPart() throws IOException {
        assertEquals("*** START OF THE PROJECT GUTENBERG EBOOK 2701 ***", this.text.getPart(1, 2).getText().getFirst());
        assertEquals("", this.text.getPart(1, 2).getText().get(1));
    }

    @Test
    void testGetPart2() throws IOException {
        assertEquals("*** START OF THE PROJECT GUTENBERG EBOOK 2701 ***", this.text.getPart(1, 1).getText().getFirst());
    }


    @Test
    @DisplayName("Testing correct normalization (removing special characters and set everything to lower case)")
    void testNormalization() {
        this.text.normalize();
        assertEquals(" start of the project gutenberg ebook 2701 ", this.text.getLine(1));
    }

    @Test
    void testFilter() throws IOException {
        this.text = this.text.getPart(1, 69);
        ArrayList<String> actual = this.text.getPart(30, 30).getText();
        assertEquals(actual, this.text.filterLines("The", "Street"));
    }

    @Test
    void testHowOften1() throws IOException {
        this.text = this.text.getPart(1, 69);
        assertEquals(12, this.text.howOften("The"));
    }

    @Test
    void testHowOften2() throws IOException {
        this.text = this.text.getPart(1, 69);
        assertEquals(2, this.text.howOften("THE"));
    }

    @Test
    void testAllHowOften() throws IOException {
        this.text = this.text.getPart(1, 8);
        this.text.normalize();
        //log.info(this.text.sortedAllHowOften(8).toString());
        assertEquals("the", this.text.sortedAllHowOften(8).getFirst().getKey());
    }

    @Test
    void testFindMostFrequentNext() throws IOException {
        this.text = this.text.getPart(1, 209);
        this.text.normalize();
        //log.info(this.text.sortedAllHowOften(8).toString());
        assertEquals("the", this.text.findMostFrequentNext("of"));
    }

    @Test
    void testFindLinesWithWords() throws IOException {
        this.text = this.text.getPart(1, 209);
        this.text.normalize();
        this.text.findLinesWithWord("the");
        //log.info(this.text.sortedAllHowOften(8).toString());
        assertEquals(56, this.text.getText().size());
    }
}
