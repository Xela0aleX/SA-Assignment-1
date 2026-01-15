package documents;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class DocumentFactory {
    private static final Map<String, Supplier<Document>> registry = new HashMap<>();

    static {
        registry.put("HTML", HtmlDocument::new);
        registry.put("PDF", PdfDocument::new);
        registry.put("Word", WordDocument::new);
    }

    public static Document createDocument(String type) {
        Supplier<Document> supplier = registry.get(type);
        if (supplier == null) {
            throw new IllegalArgumentException("Unknown document type: " + type);
        }
        return supplier.get();
    }
    
    public static String[] getAvailableTypes() {
        return registry.keySet().toArray(new String[0]);
    }
}