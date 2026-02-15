package business;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import dal.TFIDFCalculator;

// tests for the TF-IDF scoring algorithm - positive cases

public class TFIDFCalculatorTest {
    
    private TFIDFCalculator calc;
    
    @BeforeEach
    public void init() {
        calc = new TFIDFCalculator();
    }
    
    @Test
    @DisplayName("basic tfidf with a small corpus")
    public void testBasicScore() {
        calc.addDocumentToCorpus("مرحبا بك في البرنامج");
        calc.addDocumentToCorpus("هذا برنامج لتحرير النصوص");
        calc.addDocumentToCorpus("يمكنك كتابة النص هنا");
        
        double score = calc.calculateDocumentTfIdf("مرحبا بك في تحرير النص");
        
        // score should be a positive number, not something weird
        assertTrue(score > 0);
        assertFalse(Double.isNaN(score));
        assertFalse(Double.isInfinite(score));
    }
    
    @Test
    @DisplayName("same doc calculated twice should give same result")
    public void testConsistentScore() {
        calc.addDocumentToCorpus("النص الأول");
        calc.addDocumentToCorpus("النص الثاني");
        
        String doc = "النص الأول والثاني";
        double first = calc.calculateDocumentTfIdf(doc);
        double second = calc.calculateDocumentTfIdf(doc);
        
        // should get the exact same score both times
        assertEquals(first, second, 0.01);
    }
    
    @Test
    @DisplayName("adding more docs to corpus changes the score")
    public void testCorpusSizeMatters() {
        TFIDFCalculator small = new TFIDFCalculator();
        small.addDocumentToCorpus("مرحبا");
        
        TFIDFCalculator big = new TFIDFCalculator();
        big.addDocumentToCorpus("مرحبا");
        big.addDocumentToCorpus("أهلا");
        big.addDocumentToCorpus("السلام");
        
        double s1 = small.calculateDocumentTfIdf("مرحبا");
        double s2 = big.calculateDocumentTfIdf("مرحبا");
        
        // different corpus size = different idf values = different score
        assertNotEquals(s1, s2);
    }
}