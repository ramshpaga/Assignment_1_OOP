import java.util.Scanner;

public void Task1() {
    Scanner sc = new Scanner(System.in);
    int lockerAmount = sc.nextInt();

    Locker[] lockers;
    for (int i = 1; i < lockerAmount; i++) {
        lockers[i] = new Locker(i, sc.nextInt());
    }

    for (int i = 1; i < lockerAmount; i++) {
        System.out.println();
    }
}
void main() {

}
