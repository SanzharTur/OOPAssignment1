import java.util.Scanner;
import java.util.ArrayList;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(String.format("Enter a command:%n1. Number - How many lockers there are. After that (on the next line) enter their sizes separated with spaces (integers)%n" +
                "2. put Name BagSize - Name of student and its bag's size to put into some locker%n" +
                "3. take Name - Name of student that wants to take the bag%n" +
                "4. status - current lockers status%n" +
                "5. where Name - find where the person put his bag%n" +
                "6. report - current locker room's status (report)%n" +
                "7. exit - stop the program"));
        String qu;
        boolean lockerCreated = false;
        LockerRoom theRoom = new LockerRoom();
        boolean run=true;
        while (run) {
            if (scanner.hasNextInt() && !lockerCreated) {
                int n = scanner.nextInt();
                scanner.nextLine();
                if (n < 1 || n > 100) {
                    System.out.println("Error: Room has to contain 1-100 locker places");
                    continue;
                }
                theRoom.setCapacity(n);
                String line = scanner.nextLine();
                String[] sizesString = line.trim().split("\\s+");
                if (sizesString.length < n) n = sizesString.length;
                for (int i=0; i<n; i++) {
                    try {
                        System.out.println(theRoom.addLocker(Integer.parseInt(sizesString[i])));
                    } catch (NumberFormatException e) {
                        System.out.println(String.format("Error: Expected integer size. Locker %d is not built", i));
                    }
                }
                lockerCreated = true;
                continue;
            }
            qu = scanner.nextLine();
            switch (qu.split(" ")[0]) {
                case ("put"):
                    try {
                        String name = qu.split(" ")[1];
                        int bagSize = Integer.parseInt(qu.split(" ")[2]);
                        Student student = new Student(name, bagSize);
                        System.out.println(theRoom.put(student));
                    } catch (Exception e) {
//                        System.out.println(e);
                        System.out.println("Error: Incorrect format");
                    }
                    break;
                case ("take"):
                    try {
                        String name = qu.split(" ")[1];
                        System.out.println(theRoom.take(name));
                    } catch (Exception e) {
                        System.out.println("Error: Incorrect format");
                    }
                    break;
                case ("status"):
                    try {
                        System.out.println(theRoom.status());
                    } catch (Exception e) {
                        System.out.println("Error: Incorrect format");
                    }
                    break;
                case ("where"):
                    try {
                        String name = qu.split(" ")[1];
                        System.out.println(theRoom.where(name));
                    } catch (Exception e) {
                        System.out.println("Error: Incorrect format");
                    }
                    break;
                case ("report"):
                    try {
                        System.out.println(theRoom.report());
                    } catch (Exception e) {
                        System.out.println("Error: Incorrect format");
                    }
                    break;
                case ("exit"):
                    run = false;
                    break;
            }
        }
    }
}