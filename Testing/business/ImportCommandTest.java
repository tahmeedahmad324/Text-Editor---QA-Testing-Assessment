package business;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import bll.ImportCommand;
import bll.IEditorBO;
import java.io.File;
import java.io.FileWriter;

// testing the import command from command pattern
// uses a stub so we don't need the database running

public class ImportCommandTest {
    
    private IEditorBO bo;
    private File tempFile;
    
    @BeforeEach
    public void setup() throws Exception {
        bo = new StubEditorBO();
        
        // make a temp test file with some arabic content
        tempFile = File.createTempFile("test", ".txt");
        FileWriter writer = new FileWriter(tempFile);
        writer.write("مرحبا بك في البرنامج");
        writer.close();
    }
    
    @AfterEach
    public void cleanup() {
        if (tempFile != null && tempFile.exists()) {
            tempFile.delete();
        }
    }
    
    @Test
    @DisplayName("import a valid txt file")
    public void testValidImport() {
        ImportCommand cmd = new ImportCommand(bo, tempFile, "testFile.txt");
        boolean result = cmd.execute();
        assertTrue(result);
    }
    
    @Test
    @DisplayName("null file should fail")
    public void testNullFile() {
        ImportCommand cmd = new ImportCommand(bo, null, "test.txt");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("empty filename should fail")
    public void testEmptyFilename() {
        ImportCommand cmd = new ImportCommand(bo, tempFile, "");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("file that doesnt exist")
    public void testNonExistentFile() {
        File fake = new File("nonexistent_file_12345.txt");
        ImportCommand cmd = new ImportCommand(bo, fake, "fake.txt");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("null filename should fail")
    public void testNullFilename() {
        ImportCommand cmd = new ImportCommand(bo, tempFile, null);
        boolean result = cmd.execute();
        assertFalse(result);
    }
}
