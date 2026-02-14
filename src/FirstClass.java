package src;

public class FirstClass {
    public static void main(String[] args) {
        Phone firstPhone = new Phone(123001, "iphone 15pro", 200);
        Phone secondPhone = new Phone(123002, "samsung galaxy s20", 220);
        Phone thirdPhone = new Phone(123003, "realme 15pro", 250);
        System.out.println("Задача 1");
        System.out.println("Первый телефон. Номер: " + firstPhone.number + " модель: " + firstPhone.model + " вес: " + firstPhone.weight +
                "\n" + "Второй телефон. Номер: " + secondPhone.number + " модель: " + secondPhone.model + " вес: " + secondPhone.weight +
                "\n" + "Третий телефон. Номер: " + thirdPhone.number + " модель: " + thirdPhone.model + " вес: " + thirdPhone.weight);

        int getNumberForFirst = firstPhone.getNumber();
        int getNumberForSecond = secondPhone.getNumber();
        int getNumberForThird = thirdPhone.getNumber();

        firstPhone.receiveCall("Andrew");
        secondPhone.receiveCall("Anna");
        thirdPhone.receiveCall("Dmitriy");

        firstPhone.receiveCall("andrew", 123100);
        secondPhone.receiveCall("Anna", 123200);
        thirdPhone.receiveCall("Dmitriy", 123300);

        firstPhone.sendMessage(321001, 321002, 321003);

    }
}
