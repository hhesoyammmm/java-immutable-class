package ru.aston.hometask.proxy;

public class DocumentProxy implements Document {

    private final RealDocument realDocument;
    private final boolean accessAllowed;

    public DocumentProxy(String content, boolean accessAllowed) {
        this.realDocument = new RealDocument(content);
        this.accessAllowed = accessAllowed;
    }

    @Override
    public String read() {
        if (!accessAllowed) {
            return "Доступ запрещён.";
        }
        return realDocument.read();
    }
}
