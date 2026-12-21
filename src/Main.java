import java.util.Scanner;

public class Main {
    public static void Task1() {
        Scanner sc = new Scanner(System.in);

        int lockerAmount = -1;
        while (lockerAmount < 1 && sc.hasNext()) {
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                if (value < 1) {
                    System.out.println("Error: locker count must be at least 1");
                } else {
                    lockerAmount = value;
                }
            } else {
                sc.next();
                System.out.println("Error: locker count must be a whole number");
            }
        }

        if (lockerAmount < 1) {
            return;
        }

        Locker[] lockers = new Locker[lockerAmount];
        int count = 0;

        for (int i = 0; i < lockerAmount; i++) {
            if (!sc.hasNext()) {
                break;
            }
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Error: locker size must be a whole number");
                continue;
            }
            int size = sc.nextInt();
            try {
                lockers[count] = new Locker(count + 1, size);
                count++;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
        }
    }

    public static void main(String[] args) {
        Task1();
    }
}