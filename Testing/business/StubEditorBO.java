package business;

import bll.IEditorBO;
import dto.Documents;
import dto.Pages;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

// simple stub that fakes the business layer for testing commands
// no database needed - everything is in memory

public class StubEditorBO implements IEditorBO {
    
    private List<Documents> files = new ArrayList<>();
    private int nextId = 1;
    
    @Override
    public boolean importTextFiles(File file, String fileName) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            reader.close();
            
            String ext = getFileExtension(fileName);
            if (!ext.equalsIgnoreCase("txt") && !ext.equalsIgnoreCase("md5")) {
                return false;
            }
            
            List<Pages> pages = new ArrayList<>();
            pages.add(new Pages(nextId, nextId, 1, content.toString()));
            Documents doc = new Documents(nextId, fileName, "hash" + nextId, "2026-01-01", "2026-01-01", pages);
            files.add(doc);
            nextId++;
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public Documents getFile(int id) {
        for (Documents doc : files) {
            if (doc.getId() == id) return doc;
        }
        return null;
    }
    
    @Override
    public List<Documents> getAllFiles() {
        return files;
    }
    
    @Override
    public String getFileExtension(String fileName) {
        int dot = fileName.lastIndexOf('.');
        return (dot == -1) ? "" : fileName.substring(dot + 1);
    }
    
    @Override
    public String transliterate(int pageId, String arabicText) {
        // just return a fake transliteration
        return "transliterated: " + arabicText;
    }
    
    // the rest we dont need for command tests
    @Override public boolean createFile(String n, String c) { return false; }
    @Override public boolean updateFile(int i, String f, int p, String c) { return false; }
    @Override public boolean deleteFile(int id) { return false; }
    @Override public List<String> searchKeyword(String k) { return new ArrayList<>(); }
    @Override public Map<String, String> lemmatizeWords(String t) { return new HashMap<>(); }
    @Override public Map<String, List<String>> extractPOS(String t) { return new HashMap<>(); }
    @Override public Map<String, String> extractRoots(String t) { return new HashMap<>(); }
    @Override public double performTFIDF(List<String> u, String s) { return 0; }
    @Override public Map<String, Double> performPMI(String c) { return new HashMap<>(); }
    @Override public Map<String, Double> performPKL(String c) { return new HashMap<>(); }
    @Override public Map<String, String> stemWords(String t) { return new HashMap<>(); }
    @Override public Map<String, String> segmentWords(String t) { return new HashMap<>(); }
}
