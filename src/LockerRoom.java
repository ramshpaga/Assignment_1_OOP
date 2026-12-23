public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            System.out.println("Error: locker room capacity must be at least 1");
            this.lockers = new Locker[0];
        } else {
            this.lockers = new Locker[capacity];
        }
        this.count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            System.out.println("Error: locker room is full");
            return;
        }
        try {
            lockers[count] = new Locker(count + 1, size);
            count++;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public Locker findLocker(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        String target = name.trim();
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()
                    && lockers[i].getOwner().getName().equals(target)) {
                return lockers[i];
            }
        }
        return null;
    }

    public void put(Student student) {
        if (student == null) {
            System.out.println("Error: student cannot be null");
            return;
        }
        if (findLocker(student.getName()) != null) {
            System.out.println("Error: " + student.getName() + " already has a locker");
            return;
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null
                        || current.getSize() < best.getSize()
                        || (current.getSize() == best.getSize()
                        && current.getNumber() < best.getNumber())) {
                    best = current;
                }
            }
        }

        if (best == null) {
            System.out.println("Error: no free locker for " + student.getName());
            return;
        }

        best.put(student);
        System.out.println(student.getName() + " -> locker "
                + best.getNumber() + " (" + best.getSize() + " l)");
    }

    public void take(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: student name cannot be empty");
            return;
        }
        String target = name.trim();
        Locker locker = findLocker(target);
        if (locker == null) {
            System.out.println("Error: " + target + " has no locker");
            return;
        }

        locker.take();
        System.out.println(target + " took the bag from locker " + locker.getNumber());
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return lockers.length;
    }

    public Locker getLocker(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return lockers[index];
    }
}