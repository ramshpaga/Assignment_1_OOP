public class Student {
    private String name;
    private int bagSize;

    public Student(String Name, int BagSize) {
        this.name = Name;
        this.bagSize = BagSize;
    }

    public void setBagSize(int size) {
        bagSize = size;
    }

    public String getName() { return name; }

    public int getBagSize() {
        return bagSize;
    }
}
