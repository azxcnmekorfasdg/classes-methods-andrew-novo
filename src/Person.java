package src;

public class Person {
    String fullName;
    int age;


    public void move(){
        System.out.println("Петров В.В идет");
    }
    public void talk(){
        System.out.println("Петров В.В говорит");
    }
    public Person(){

    }
    public Person(String fullName, int age){
        this.fullName = fullName;
        this.age = age;
    }



}
