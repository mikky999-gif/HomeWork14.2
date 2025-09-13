public class Author {
// 2. Создайте класс Author, который содержит в себе данные об имени и фамилии автора.
    private String name;
    private String surname;

//3. Напишите конструкторы для обоих классов, заполняющие все поля.
    public Author (String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

//4. Создайте геттеры для всех полей автора и всех полей книги.
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }
}
