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

    public static void Task2() {
        Scanner sc = new Scanner(System.in);

        int lockerAmount = -1;
        while (lockerAmount < 1 && sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                int value = Integer.parseInt(line);
                if (value < 1) {
                    System.out.println("Error: locker count must be at least 1");
                } else {
                    lockerAmount = value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: locker count must be a whole number");
            }
        }

        if (lockerAmount < 1) {
            return;
        }

        LockerRoom room = new LockerRoom(lockerAmount);
        int processed = 0;

        while (processed < lockerAmount && sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split("\\s+");
            for (String word : words) {
                if (processed >= lockerAmount) {
                    System.out.println("Error: extra locker size ignored: " + word);
                    continue;
                }
                processed++;
                try {
                    int size = Integer.parseInt(word);
                    room.addLocker(size);
                } catch (NumberFormatException e) {
                    System.out.println("Error: locker size must be a whole number");
                }
            }
        }

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split("\\s+");
            String command = words[0];

            if (command.equals("put")) {
                if (words.length != 3) {
                    System.out.println("Error: usage: put <name> <bagSize>");
                    continue;
                }
                try {
                    int bagSize = Integer.parseInt(words[2]);
                    Student student = new Student(words[1], bagSize);
                    room.put(student);
                } catch (NumberFormatException e) {
                    System.out.println("Error: bag size must be a whole number");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (command.equals("take")) {
                if (words.length != 2) {
                    System.out.println("Error: usage: take <name>");
                    continue;
                }
                room.take(words[1]);
            } else if (command.equals("status")) {
                if (words.length != 1) {
                    System.out.println("Error: usage: status");
                    continue;
                }
                if (room.getCount() == 0) {
                    System.out.println("No lockers in the room");
                } else {
                    for (int i = 0; i < room.getCount(); i++) {
                        Locker locker = room.getLocker(i);
                        if (locker.isFree()) {
                            System.out.println("Locker " + locker.getNumber() + " (" + locker.getSize() + " l): free");
                        } else {
                            Student owner = locker.getOwner();
                            System.out.println("Locker " + locker.getNumber() + " (" + locker.getSize() + " l): "
                                    + owner.getName() + ", bag " + owner.getBagSize() + " l");
                        }
                    }
                }
            } else if (command.equals("exit") || command.equals("quit")) {
                return;
            } else {
                System.out.println("Error: unknown command: " + command);
            }
        }
    }

    public static void main(String[] args) {
        Task1();
        Task2();
    }
}