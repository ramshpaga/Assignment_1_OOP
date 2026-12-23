import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            LockerRoom room = readLockerRoom(sc);
            if (room == null) {
                return;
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
                } else if (command.equals("where")) {
                    if (words.length != 2) {
                        System.out.println("Error: usage: where <name>");
                        continue;
                    }
                    Locker found = room.findLocker(words[1]);
                    if (found == null) {
                        System.out.println("Error: " + words[1] + " has no locker");
                    } else {
                        System.out.println(words[1] + ": locker " + found.getNumber());
                    }
                } else if (command.equals("status")) {
                    if (words.length != 1) {
                        System.out.println("Error: usage: status");
                        continue;
                    }
                    printStatus(room);
                } else if (command.equals("report")) {
                    if (words.length != 1) {
                        System.out.println("Error: usage: report");
                        continue;
                    }
                    printReport(room);
                } else if (command.equals("exit") || command.equals("quit")) {
                    return;
                } else {
                    System.out.println("Error: unknown command: " + command);
                }
            }
        }
    }

    private static LockerRoom readLockerRoom(Scanner sc) {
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
            return null;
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
        return room;
    }

    private static String formatLocker(Locker locker, boolean showEmpty) {
        String base = "Locker " + locker.getNumber() + " (" + locker.getSize() + " l): ";
        if (locker.isFree()) {
            return base + "free";
        }
        Student owner = locker.getOwner();
        String occupied = base + owner.getName() + ", bag " + owner.getBagSize() + " l";
        if (showEmpty) {
            return occupied + ", empty " + locker.getEmptySpace() + " l";
        }
        return occupied;
    }

    private static void printStatus(LockerRoom room) {
        if (room.getCount() == 0) {
            System.out.println("No lockers in the room");
            return;
        }
        for (int i = 0; i < room.getCount(); i++) {
            System.out.println(formatLocker(room.getLocker(i), false));
        }
    }

    private static void printReport(LockerRoom room) {
        if (room.getCount() == 0) {
            System.out.println("No lockers in the room");
        }

        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int totalBags = 0;
        int totalEmpty = 0;

        for (int i = 0; i < room.getCount(); i++) {
            Locker locker = room.getLocker(i);
            System.out.println(formatLocker(locker, true));
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += locker.getSize();
                totalBags += locker.getOwner().getBagSize();
                totalEmpty += locker.getEmptySpace();
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + room.getCount());
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume
                + " l (bags " + totalBags + " l, empty " + totalEmpty + " l)");
    }
}