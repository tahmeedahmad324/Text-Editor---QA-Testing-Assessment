package business;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import dal.TFIDFCalculator;

// negative / edge case tests for TF-IDF
// making sure it doesn't crash on weird inputs

public class TFIDFNegativeTest {
    
    private TFIDFCalculator calc;
    
    @BeforeEach
    public void init() {
        calc = new TFIDFCalculator();
        calc.addDocumentToCorpus("مرحبا بك");
    }
    
    @Test
    @DisplayName("empty string shouldn't crash")
    public void testEmptyInput() {
        // this might throw or return 0
        assertDoesNotThrow(() -> {
            calc.calculateDocumentTfIdf("");
        });
    }
    
    @Test
    @DisplayName("just whitespace")
    public void testWhitespace() {
        assertDoesNotThrow(() -> {
            calc.calculateDocumentTfIdf("     \n\t   ");
        });
    }
    
    @Test
    @DisplayName("special characters only - no real words")
    public void testSpecialChars() {
        assertDoesNotThrow(() -> {
            double score = calc.calculateDocumentTfIdf("!@#$%^&*()");
            // just make sure its not NaN
            assertFalse(Double.isNaN(score));
        });
    }
    
    @Test
    @DisplayName("numbers only input")
    public void testNumbersOnly() {
        assertDoesNotThrow(() -> {
            calc.calculateDocumentTfIdf("123 456 789");
        });
    }
    
    @Test
    @DisplayName("what happens with an empty corpus")
    public void testNoCorpus() {
        TFIDFCalculator fresh = new TFIDFCalculator();
        // no documents added to corpus at all
        assertDoesNotThrow(() -> {
            fresh.calculateDocumentTfIdf("مرحبا");
        });
    }
}