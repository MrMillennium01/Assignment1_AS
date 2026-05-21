import lombok.Getter;

import java.io.IOException;
import java.util.ArrayList;

public class Analysis {
    private TextRange text;
    @Getter
    private final int startIndex;
    @Getter
    private final int endIndex;

    public Analysis(int startIndex, int endIndex, String name) throws IOException {
        this.text = new TextRange(startIndex, endIndex, name);
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }
}
