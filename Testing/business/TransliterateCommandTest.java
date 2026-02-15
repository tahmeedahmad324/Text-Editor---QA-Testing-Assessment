package business;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import bll.TransliterateCommand;
import bll.ImportCommand;
import bll.IEditorBO;
import dto.Documents;
import java.io.File;
import java.io.FileWriter;

// testing transliterate command from command pattern
// uses a stub so we dont need the database running

public class TransliterateCommandTest {
    
    private IEditorBO bo;
    private int testPageId;
    
    @BeforeEach
    public void setup() throws Exception {
        bo = new StubEditorBO();
        
        // import a doc so we have a page to transliterate
        File tempFile = File.createTempFile("translit", ".txt");
        FileWriter writer = new FileWriter(tempFile);
        writer.write("مرحبا بك");
        writer.close();
        
        ImportCommand importCmd = new ImportCommand(bo, tempFile, "translitTest.txt");
        importCmd.execute();
        
        // get the page id from the imported doc
        for (Documents doc : bo.getAllFiles()) {
            if (doc.getName().equals("translitTest.txt")) {
                if (doc.getPages().size() > 0) {
                    testPageId = doc.getPages().get(0).getPageId();
                }
                break;
            }
        }
        
        tempFile.delete();
    }
    
    @Test
    @DisplayName("transliterate valid arabic text")
    public void testValidTransliterate() {
        TransliterateCommand cmd = new TransliterateCommand(bo, testPageId, "السلام عليكم");
        boolean result = cmd.execute();
        
        assertTrue(result);
        assertNotNull(cmd.getResult());
        assertFalse(cmd.getResult().isEmpty());
    }
    
    @Test
    @DisplayName("empty text should fail")
    public void testEmptyText() {
        TransliterateCommand cmd = new TransliterateCommand(bo, testPageId, "");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("null text should fail")
    public void testNullText() {
        TransliterateCommand cmd = new TransliterateCommand(bo, testPageId, null);
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("invalid page id should fail")
    public void testInvalidPageId() {
        TransliterateCommand cmd = new TransliterateCommand(bo, -1, "مرحبا");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("result should be accessible after execute")
    public void testResultAccessibility() {
        TransliterateCommand cmd = new TransliterateCommand(bo, testPageId, "أهلا");
        cmd.execute();
        
        String result = cmd.getResult();
        assertNotNull(result);
    }
    
    @Test
    @DisplayName("whitespace only text should fail")
    public void testWhitespaceOnly() {
        TransliterateCommand cmd = new TransliterateCommand(bo, testPageId, "   \n\t   ");
        boolean result = cmd.execute();
        assertFalse(result);
    }
}
