package data;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import dal.HashCalculator;

// testing that the MD5 hash works properly for file integrity checks

public class HashIntegrityTest {
    
    @Test
    @DisplayName("same text = same hash")
    public void testSameContent() throws Exception {
        String text = "مرحبا بك في البرنامج";
        
        String h1 = HashCalculator.calculateHash(text);
        String h2 = HashCalculator.calculateHash(text);
        
        assertEquals(h1, h2);
    }
    
    @Test
    @DisplayName("different text = different hash")
    public void testDifferentContent() throws Exception {
        String h1 = HashCalculator.calculateHash("مرحبا بك في البرنامج");
        String h2 = HashCalculator.calculateHash("مرحبا بك في البرنامج الجديد");
        
        assertNotEquals(h1, h2);
    }
    
    @Test
    @DisplayName("even a tiny change should flip the hash")
    public void testSmallEdit() throws Exception {
        // simulating what happens when user edits a file slightly
        String before = HashCalculator.calculateHash("مرحبا");
        String after = HashCalculator.calculateHash("مرحباً");  // added tashkeel
        
        assertNotEquals(before, after, "editing a file should change the hash");
    }
    
    @Test
    @DisplayName("empty string still gives a valid hash")
    public void testEmptyString() throws Exception {
        String hash = HashCalculator.calculateHash("");
        
        assertNotNull(hash);
        assertFalse(hash.isEmpty());
    }
    
    @Test
    @DisplayName("hash should be 32 hex chars (MD5)")
    public void testHashLength() throws Exception {
        String hash = HashCalculator.calculateHash("test content");
        
        // MD5 = 32 hex characters
        assertEquals(32, hash.length());
        // should only contain hex digits
        assertTrue(hash.matches("[a-fA-F0-9]+"));
    }
}