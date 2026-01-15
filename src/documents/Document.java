package documents;

public interface Document {
    void open();
    void save(String path);
    void setContent(String content);
}