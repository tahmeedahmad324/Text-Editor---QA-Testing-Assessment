package business;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import bll.ExportCommand;
import bll.ImportCommand;
import bll.IEditorBO;
import dto.Documents;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;

// testing the export command from command pattern
// uses a stub so we dont need the database running

public class ExportCommandTest {
    
    private IEditorBO bo;
    private File tempFile;
    private int testDocId;
    
    @BeforeEach
    public void init() throws Exception {
        bo = new StubEditorBO();
        
        // import a test doc first so we have something to export
        tempFile = File.createTempFile("import", ".txt");
        FileWriter writer = new FileWriter(tempFile);
        writer.write("النص العربي للاختبار");
        writer.close();
        
        ImportCommand importCmd = new ImportCommand(bo, tempFile, "exportTestFile.txt");
        importCmd.execute();
        
        // find the doc we just imported
        for (Documents doc : bo.getAllFiles()) {
            if (doc.getName().equals("exportTestFile.txt")) {
                testDocId = doc.getId();
                break;
            }
        }
    }
    
    @AfterEach
    public void cleanup() {
        if (tempFile != null && tempFile.exists()) {
            tempFile.delete();
        }
        // cleanup any exported files
        new File("exported_test.txt").delete();
        new File("content_check.txt").delete();
    }
    
    @Test
    @DisplayName("export an existing document")
    public void testValidExport() throws Exception {
        String exportPath = "exported_test.txt";
        ExportCommand cmd = new ExportCommand(bo, testDocId, exportPath);
        boolean result = cmd.execute();
        
        assertTrue(result);
        
        // check if the file actually got created
        File exported = new File(exportPath);
        assertTrue(exported.exists());
    }
    
    @Test
    @DisplayName("export with invalid doc id")
    public void testInvalidDocId() {
        ExportCommand cmd = new ExportCommand(bo, -1, "test.txt");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("export with empty path")
    public void testEmptyPath() {
        ExportCommand cmd = new ExportCommand(bo, testDocId, "");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("export with null path")
    public void testNullPath() {
        ExportCommand cmd = new ExportCommand(bo, testDocId, null);
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("export a doc that doesnt exist")
    public void testNonExistentDoc() {
        ExportCommand cmd = new ExportCommand(bo, 99999, "output.txt");
        boolean result = cmd.execute();
        assertFalse(result);
    }
    
    @Test
    @DisplayName("exported content should match original")
    public void testExportedContent() throws Exception {
        String exportPath = "content_check.txt";
        ExportCommand cmd = new ExportCommand(bo, testDocId, exportPath);
        cmd.execute();
        
        // read the exported file
        File exported = new File(exportPath);
        BufferedReader reader = new BufferedReader(new FileReader(exported));
        StringBuilder content = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            content.append(line);
        }
        reader.close();
        
        // should have the text we originally imported
        assertTrue(content.toString().contains("النص"));
    }
}
