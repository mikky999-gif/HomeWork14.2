public class App {
/*Напишите небольшой библиотечный справочник, где хранится информация о книгах.
Рекомендуем создать отдельный класс, например с именем Main или App, в нем объявить метод main и в нем протестировать
работу вашего кода.*/
    public static void main(String[] args) {
        System.out.println("Добро пожаловать в нашу библиотеку!");

/*6. В методе main создайте несколько объектов «Книга» (достаточно двух) и несколько объектов «Автор» (достаточно тоже двух)
и инициализируйте их. Учтите, что авторы являются обязательными и книги не могут создаваться без авторов.
Метод main не должен находиться в классах Book и Author.
Создайте отдельный класс для запуска приложения и объявите метод main в нем.*/
        Author author1 = new Author("Alexsander", "Pushkin");
        System.out.println("Автор 1: " + author1.getName() + " " + author1.getSurname());
        Book book1 = new Book("Capitan`s daughter", author1, 2015);
        System.out.println("Книга 1: " + book1.getTitle() + " " + book1.getFull().getName() + " " + book1.getFull().getSurname() + " " + book1.getYear());

        Author author2 = new Author("Mikail", "Prishvin");
        System.out.println("Автор 2: " + author2.getName() + " " + author2.getSurname());
        Book book2 = new Book("Eyes of the earth", author2, 2020);
        System.out.println("Книга 2: " + book2.getTitle() + " " + book2.getFull().getName() + " " + book2.getFull().getSurname() + " " + book2.getYear());

//7. В том же методе main измените год публикации одной из книг с помощью сеттера.
        book2.setYear(1987);
        System.out.println("Новый год издания книги 2 - " + book2.getYear());
    }
}
