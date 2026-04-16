public class Book {
    private String title;
    private Author author;
    private int publicateYear;

    public Book(String title, Author author , int publicateYear) {
        this.title = title;
        this.author = author;
        this.publicateYear = publicateYear;
    }
    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }
    public int getPublicateYear() {
        return publicateYear;
    }

    public void setPublicateYear(int publicateYear) {
        this.publicateYear = publicateYear;
    }

}

