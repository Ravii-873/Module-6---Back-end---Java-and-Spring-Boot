package dev.ravi.spring_1.model;

public class BookModel {
    private Long id;
    private String title;
    private int pubYear;

    public BookModel(Long id, String title, int pubYear){
        this.id = id;
        this.title = title;
        this.pubYear = pubYear;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public int getPubYear() {
        return pubYear;
    }
    public void setPubYear(int pubYear) {
        this.pubYear = pubYear;
    }
}
