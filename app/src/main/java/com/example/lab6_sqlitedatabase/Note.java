package com.example.lab6_sqlitedatabase;

public class Note {
    private int id;
    private String content;

    // Các hàm khởi tạo (Constructors)
    public Note() {}

    public Note(int id, String content) {
        this.id = id;
        this.content = content;
    }

    public Note(String content) {
        this.content = content;
    }

    // Các hàm Get/Set
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    // Hàm này giúp ListView tự động lấy đúng nội dung để hiển thị
    @Override
    public String toString() {
        return content;
    }
}