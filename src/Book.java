public class Book {
/*1. Создайте класс Book, который будет содержать в себе данные о названии, авторе и годе публикации книги.
Убедитесь, что типы полей класса Book выбраны правильно: это String, Author и int.*/
    private String title;
    private Author full;
    private int year;

//3. Напишите конструкторы для обоих классов, заполняющие все поля.
    public Book (String title, Author full, int year) {
        this.title = title;
        this.full = full;
        this.year = year;
    }
//4. Создайте геттеры для всех полей автора и всех полей книги.
    public String getTitle() {
        return title;
    }

    public Author getFull() {
        return full;
    }

    public int getYear() {
        return year;
    }
//5. Создайте сеттер для поля «Год публикации» у книги.
    public void setYear(int year) {
        this.year = year;
    }
}
