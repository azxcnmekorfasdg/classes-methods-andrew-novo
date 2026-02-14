package src;

public class Phone {
    int number;
    String model;
    int weight;


    public Phone(int number, String model, int weight){
        this.number = number;
        this.model = model;
        this.weight = weight;
    }
    public Phone(int number, String model) {
        this.number = number;
        this.model = model;
    }
    public Phone(){

    }

    public void receiveCall(String name){
        System.out.println("Звонит: " + name);
    }
    public void receiveCall(String name, int number){
        System.out.println("Звонит: " + name + " с номера: " + number);
    }
    public void sendMessage(int... phoneNumbers){
        System.out.print("Номера телефонов на которые будут отправлены сообщения: ");
        for(int i = 0; i < phoneNumbers.length; i++){
            int phone = phoneNumbers[1];
            System.out.print(phone + " ");
        }
    }
    public int getNumber(){
        return number;
    }






}
