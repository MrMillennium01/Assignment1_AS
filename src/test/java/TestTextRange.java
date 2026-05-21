import com.sun.tools.javac.Main;
import lombok.extern.java.Log;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@Log
public class TestTextRange {
    private TextRange text;

    @BeforeEach
    void init() throws IOException {
        text = new TextRange(1, 6969);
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
    void testGetPart1(){
        assertEquals("*** START OF THE PROJECT GUTENBERG EBOOK 2701 ***", this.text.getPart(1, 2).getFirst());
        assertEquals("", this.text.getPart(1, 2).get(1));
    }

    @Test
    @DisplayName("Getting a part of the text - incorrect use case (out of bound)")
    void testGetPart2(){
        assertNull(this.text.getPart(6969, 676767));
    }

    @Test
    @DisplayName("Testing correct normalization (removing special characters and set everything to lower case)")
    void testNormalization() {
        this.text.normalize();
        assertEquals(" start of the project gutenberg ebook 2701 ", this.text.getLine(1));
    }
}
