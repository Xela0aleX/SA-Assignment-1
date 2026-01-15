package documents;

import java.io.FileWriter;
import java.io.IOException;

public class WordDocument implements Document {
    private String content;

    @Override
    public void open() {
        System.out.println("Opening Word document...");
    }

    @Override
    public void save(String path) {
        // We use .doc extension but write RTF content, which Word opens happily.
        if (!path.endsWith(".doc") && !path.endsWith(".docx")) path += ".doc";
        
        try (FileWriter writer = new FileWriter(path)) {
            // RTF Header and Content
            String rtfContent = "{\\rtf1\\ansi\\deff0" +
                              "{\\fonttbl{\\f0 Arial;}}" +
                              "\\f0\\fs24 " + // Font Arial, Size 12 (24 half-points)
                              content.replace("\n", "\\par ") + // Handle newlines
                              "}";
            
            writer.write(rtfContent);
            System.out.println("Saved Word (RTF) to " + path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }
}