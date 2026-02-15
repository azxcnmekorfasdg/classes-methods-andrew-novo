package src;

public class Reader {
    String userFullName;
    int userTicket;
    String userFaculty;
    String userDateOfBirth;
    int userNumberPhone;

    public Reader(String userFullName, int userTicket, String userFaculty, String userDateOfBirth, int userNumberPhone) {
        this.userFullName = userFullName;
        this.userTicket = userTicket;
        this.userFaculty = userFaculty;
        this.userDateOfBirth = userDateOfBirth;
        this.userNumberPhone = userNumberPhone;
    }

    public Reader() {}

    public String bookEnding(int count){
        if(count % 10 == 1 && count % 100 != 11){
            return "книгу";
        }else if(count % 10 >= 2 && count % 10 <= 4 && (count % 100 < 10 || count % 100 >= 20)) {
            return "книги";
        } else {
            return "книг";
        }
    }
    public void takeBook(int countBooks) {
        System.out.println(userFullName + " взял: " + countBooks + " " + bookEnding(countBooks));
    }
    public void takeBook(String[] titleBooks){
        System.out.print(userFullName + " взял книги: ");
        for(int i = 0; i < titleBooks.length; i++){
            System.out.print(titleBooks[i]);
            if(i < titleBooks.length - 1){
                System.out.print(", ");
            }
        }
        System.out.println();
    }
    public void takeBook(Book[] books){
        System.out.print(userFullName + " взял книги: ");
        for(int i = 0; i < books.length; i++){
            System.out.print(books[i].titleOfBook);
            if(i < books.length -1){
                System.out.print(", ");
            }
        }
        System.out.println();
    }
    public void returnBook(int countReturnedBooks){
        System.out.println(userFullName + " вернул " + countReturnedBooks + " " + bookEnding(countReturnedBooks));
    }
    public void returnBook(String[] titleBooks){
        System.out.print(userFullName + " вернул книги: ");
        for(int i = 0; i < titleBooks.length; i++){
            System.out.print(titleBooks[i]);
            if(i < titleBooks.length - 1){
                System.out.print(", ");
            }
        }
        System.out.println();
    }
    public void returnBook(Book[] titleBooks){
        System.out.print(userFullName + " вернул книги: ");
        for (int i = 0; i < titleBooks.length; i++){
            System.out.print(titleBooks[i].titleOfBook);
            if(i < titleBooks.length - 1){
                System.out.print(", ");
            }
        }
    }






}
