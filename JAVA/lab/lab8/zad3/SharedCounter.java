package lab.lab8.zad3;



public class SharedCounter {
    private int count = 0;

    public synchronized int increase() {
        count++;
        return count;
    }

    public synchronized int getCount() {
        return count;
    }
}
