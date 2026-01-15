package documents;

import java.io.FileWriter;
import java.io.IOException;

public class HtmlDocument implements Document {
    private String content;

    @Override
    public void open() {
        System.out.println("Opening HTML document...");
    }

    @Override
    public void save(String path) {
        if (!path.endsWith(".html")) path += ".html";
        try (FileWriter writer = new FileWriter(path)) {
            writer.write("<html><body><pre>" + content + "</pre></body></html>");
            System.out.println("Saved HTML to " + path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }
}