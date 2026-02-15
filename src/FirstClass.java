package src;

public class FirstClass {
    public static void main(String[] args) {

        //Задание 1
        Phone firstPhone = new Phone(123001, "iphone 15pro", 200);
        Phone secondPhone = new Phone(123002, "samsung galaxy s20");
        Phone thirdPhone = new Phone();
        thirdPhone.model = "realme 15pro";
        thirdPhone.number = 123003;
        thirdPhone.weight = 250;

        System.out.println("Задача 1");
        System.out.println("Первый телефон. Номер: " + firstPhone.number + " модель: " + firstPhone.model + " вес: " + firstPhone.weight +
                "\n" + "Второй телефон. Номер: " + secondPhone.number + " модель: " + secondPhone.model +
                "\n" + "Третий телефон. Номер: " + thirdPhone.number + " модель: " + thirdPhone.model + " вес: " + thirdPhone.weight);

        int getNumberForFirst = firstPhone.getNumber();
        int getNumberForSecond = secondPhone.getNumber();
        int getNumberForThird = thirdPhone.getNumber();
        System.out.println("Номер телефона 1: " + getNumberForFirst + " Номер телефона 2: " + getNumberForSecond + " Номер телефона 3: " + getNumberForThird);

        firstPhone.receiveCall("Andrew");
        secondPhone.receiveCall("Anna");
        thirdPhone.receiveCall("Dmitriy");

        firstPhone.receiveCall("andrew", 123100);
        secondPhone.receiveCall("Anna", 123200);
        thirdPhone.receiveCall("Dmitriy", 123300);

        firstPhone.sendMessage(321001, 321002, 321003, 321004, 321005);

        //Задание 2
        System.out.println("\n" + "\n" + "Задание 2: ");
        Person firstPerson = new Person("Петров В.В.", 20);
        Person secondPerson = new Person();
        secondPerson.fullName = "Путин В.В.";
        secondPerson.age = 100;
        firstPerson.move();
        secondPerson.talk();

        //Задание 3
        System.out.println("\n" + "Задание 3: ");


        /*Reader[] readers = new Reader[3];
        readers[0] = new Reader("Петров В. В.", 12345, "Информатика", "15.05.2005", 456987);
        readers[1] = new Reader("Иванов И. И.", 12345, "Экономика", "12.02.2006", 619213);
        readers[2] = new Reader("Сидоров С. С.", 12345, "Дизайн", "24.10.2004", 326362);*/

        Reader firstReader = new Reader("Петров В. В.", 12345, "Информатика", "15.05.2005", 456987);
        Reader secondReader = new Reader("Иванов И. И.", 12345, "Экономика", "12.02.2006", 619213);
        Reader thirdReader = new Reader("Сидоров С. С.", 12345, "Дизайн", "24.10.2004", 326362);
        Reader[] readers = new Reader[]{firstReader, secondReader, thirdReader};


        Book firstBook = new Book("Приключения", "Сидоров С.С.");
        Book secondBook = new Book("Словарь", "Иванов И.И.");
        Book thirdBook = new Book("Энциклопедия", "Петров В.В.");

        firstReader.takeBook(3);

        String[] titlesStringMassive = {"Приключения", "Словарь", "Энциклопедия"};
        firstReader.takeBook(titlesStringMassive);

        Book[] books = new Book[]{firstBook, secondBook, thirdBook};
        firstReader.takeBook(books);

        firstReader.returnBook(2);
        firstReader.returnBook(titlesStringMassive);
        firstReader.returnBook(books);
    }
}
