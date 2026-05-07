public class Main{
    public static void main(String[] args){
        Person person = new Person("Ivan", "Ivanovich", 2006);
        Car car = new Car("Volvo", 2004, 3.4);
        Book book = new Book("Volvo Book", "Avtor Knigi", 2005);
        person.Info();
        car.Info();
        book.Info();
        book.metod(person, car);
    }
}
class Person{
    String name;
    String surname;
    int date;
    public Person(String a, String b, int c){
        name = a;
        surname = b;
        date = c;
    }
    public void Info(){
        System.out.println("Имя: " + this.name);
        System.out.println("Фамилия: " + this.surname);
        System.out.println("Год рождения: " + this.date);
        System.out.println();
    }
}

class Car{
    String name;
    int year;
    double volume;
    public Car(String a, int b, double c){
        name = a;
        year = b;
        volume = c;
    }
    public void Info(){
        System.out.println("Марка: " + this.name);
        System.out.println("Год выпуска: " + this.year);
        System.out.println("Объем двигателя: " + this.volume);
        System.out.println();
    }
}

class Book{
    String name;
    String author;
    int year;
    public Book(String a, String b, int c){
        name = a;
        author = b;
        year = c;
    }
    public void Info(){
        System.out.println("Название книги: " + this.name);
        System.out.println("Автор: " + this.author);
        System.out.println("Год выпуска: " + this.year);
        System.out.println();
    }
    public void metod(Person person, Car car){
        System.out.println(person.name + " читает книгу " + this.name + " про машину " + car.name);
        System.out.println();
    }
}