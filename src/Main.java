import java.util.Scanner;
import baytalhekma.*;

public class Main {
    static Scanner input = new Scanner(System.in);
    static Library library = new Library();


    public static void main(String[] args) {
        runMenu();
    }

    public static int readInt(String prompt, int min, int max){

        int num = -1;

        do {
            System.out.print(prompt);

            if(input.hasNextInt()){
                num = input.nextInt();
                input.nextLine();

                if(num < min || num > max){
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            }
            else{
                input.nextLine();
                System.out.println("That is not a number.");
            }

        } while(num < min || num > max);
        return num;
    }

    public static String readString(String prompt){
        String text;
        do {
            System.out.print(prompt);
            text = input.nextLine();

            if(text.isBlank()){
                System.out.println("This cannot be blank");
            }

        } while(text.isBlank());

        return text;
    }

    public static void printMenu(){
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    public static void runMenu(){
        int choice;

        do {
            printMenu();

            choice = readInt("Enter your choice: ", 0, 6);

           switch (choice) {
               case 1:
                   addItem();
                   break;
               case 2:
                   registerMember();
                   break;
               case 3:
                   displayItems();
                   break;
               case 4:
                   displayMembers();
                   break;
               case 5:
                   borrowItem();
                   break;
               case 6:
                   returnItem();
                   break;
               case 0:
                   System.out.println("Goodbye!");
                   break;
               default:
                   System.out.println("Wrong choice");
           }
        }while (choice != 0);
    }

    public static void addItem(){
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type =  readInt("Choose item type: ", 1, 3);

        switch (type){
            case 1:
                addBook();
                break;
            case 2:
                addMagazine();
                break;
            case 3:
                addDvd();
                break;
        }
    }

    public static void addBook() {
        int id = readInt("Enter ID: ", 1, Integer.MAX_VALUE);
        String title = readString("Enter title: ");
        String author = readString("Enter author: ");

        LibraryItem book = new Book(id, title, author);
        if (library.addItem(book)) {
            System.out.println("Item added: " + book.getSummary());
        }
    }

    public static void addMagazine() {
        int id = readInt("Enter ID: ", 1, Integer.MAX_VALUE);
        String title = readString("Enter title: ");
        int issueNumber = readInt("Enter issue number: ", 1, 2026);

        LibraryItem magazine = new Magazine(id, title, issueNumber);
        if (library.addItem(magazine)) {
            System.out.println("Item added: " + magazine.getSummary());
        }
    }

    public static void addDvd() {
        int id = readInt("Enter ID: ", 1, Integer.MAX_VALUE);
        String title = readString("Enter title: ");
        int duration = readInt("Enter duration (minutes): ", 1, Integer.MAX_VALUE);

        LibraryItem dvd = new DVD(id, title, duration);
        if (library.addItem(dvd)) {
            System.out.println("Item added: " + dvd.getSummary());
        }
    }

    public static void addStudent() {
        int id = readInt("Enter ID: ", 1, Integer.MAX_VALUE);
        String name = readString("Enter name: ");
        int grade = readInt("Enter your grade: ", 1, 12);

        Member student = new Student(id, name, grade);
        if (library.registerMember(student)) {
            System.out.println("Member registered: " + student.getSummary());
        }
    }

    public static void addTeacher() {
        int id = readInt("Enter ID: ", 1, Integer.MAX_VALUE);
        String name = readString("Enter name: ");
        String department =  readString("Enter department: ");

        Member teacher = new Teacher(id, name, department);
        if (library.registerMember(teacher)) {
            System.out.println("Member registered: " + teacher.getSummary());
        }
    }

    public static void registerMember(){
        System.out.println("1. Student");
        System.out.println("2. Teacher");

        int type = readInt("Choose member type: ", 1, 2);

        switch (type){
            case 1:
                addStudent();
                break;
            case 2:
                addTeacher();
                break;
        }
    }

    public static void displayItems(){
        library.displayItems();
    }

    public static void displayMembers(){
        library.displayMembers();
    }

    public static void borrowItem(){
        int memberId = readInt("Enter member ID: ", 1, Integer.MAX_VALUE);
        int itemId = readInt("Enter item ID: ", 1, Integer.MAX_VALUE);

        if(library.borrowItem(memberId, itemId)){
            System.out.println("Item " + itemId + " borrowed by member " + memberId + ".");
        }
    }

    public static void returnItem(){
        int memberId = readInt("Enter member ID: ", 1, Integer.MAX_VALUE);
        int itemId = readInt("Enter item ID: ", 1, Integer.MAX_VALUE);
        int daysLate = readInt("Enter days late: ", 0, Integer.MAX_VALUE);

        double fee = library.returnItem(memberId, itemId,  daysLate);

        if(fee >= 0){
            System.out.printf("Item returned. Late fee: EGP %.2f%n", fee);
        }
    }
}