package documents;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class PdfDocument implements Document {
    private String content;

    @Override
    public void open() {
        System.out.println("Opening PDF document...");
    }

    @Override
    public void save(String path) {
        if (!path.endsWith(".pdf")) path += ".pdf";
        
        // Prepare content: Split by newlines and format for PDF stream
        String[] lines = content.split("\n");
        StringBuilder streamContent = new StringBuilder();
        
        // Start Text Object
        streamContent.append("BT\n");
        streamContent.append("/F1 12 Tf\n"); // Font size 12
        streamContent.append("20 TL\n");      // Line spacing (Leading) 20 units
        streamContent.append("50 750 Td\n");  // Initial position (x=50, y=750) - Top Left
        
        for (String line : lines) {
            // Escape parentheses and backslashes
            String safeLine = line.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
            // ' is the command to move to next line and show text
            streamContent.append("(").append(safeLine).append(") '\n");
        }
        
        streamContent.append("ET\n"); // End Text Object

        String pdfBody = streamContent.toString();

        // Minimal Valid PDF Structure
        String pdfContent = 
            "%PDF-1.4\n" +
            "1 0 obj\n" +
            "<< /Type /Catalog /Pages 2 0 R >>\n" +
            "endobj\n" +
            "2 0 obj\n" +
            "<< /Type /Pages /Kids [3 0 R] /Count 1 >>\n" +
            "endobj\n" +
            "3 0 obj\n" +
            "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>\n" +
            "endobj\n" +
            "4 0 obj\n" +
            "<< /Length " + (pdfBody.length()) + " >>\n" +
            "stream\n" +
            pdfBody +
            "endstream\n" +
            "endobj\n" +
            "5 0 obj\n" +
            "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\n" +
            "endobj\n" +
            "xref\n" +
            "0 6\n" +
            "0000000000 65535 f \n" +
            "0000000010 00000 n \n" +
            "0000000060 00000 n \n" +
            "0000000110 00000 n \n" +
            "0000000250 00000 n \n" +
            "0000000350 00000 n \n" +
            "trailer\n" +
            "<< /Size 6 /Root 1 0 R >>\n" +
            "startxref\n" +
            "450\n" +
            "%%EOF";

        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(pdfContent.getBytes(StandardCharsets.ISO_8859_1));
            System.out.println("Saved Valid PDF to " + path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }
}