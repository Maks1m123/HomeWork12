

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello SkyPro!");

        Author author = new Author("Сергей", "Короедов");
        Author author1 = new Author("Василий", "Грибов");

        Book book = new Book("Бессоная ночь", author, 1925);
        Book book1 = new Book("Сонная Лощина", author1, 2015);
        book.setPublicateYear(1930);

        System.out.println("Автор  " + book.getAuthor().getName() + " " + book.getAuthor().getLastname());
        System.out.println("Книга  " + book.getTitle() + " , год " + book.getPublicateYear());

        System.out.println("Автор 2 " + book1.getAuthor().getName() + " " + book1.getAuthor().getLastname());
        System.out.println("Книга 2 " + book1.getTitle() + " , год " + book1.getPublicateYear());


    }
}