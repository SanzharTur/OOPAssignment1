public class Locker {
    private int number;
    private int size;
    private Student owner;

    public boolean isFree() {
        return (this.owner == null);
    }

    public void put(Student student) {
        this.owner = student;
    }

    public void take() {
        this.owner = null;
    }

    public int getSize() {
        return this.size;
    }

    public int getNumber() {
        return this.number;
    }

    public Student getOwner() {
        return this.owner;
    }

    public int getEmptySpace() {
        return this.getSize() - this.owner.getBagSize();
    }

    public Locker(int number, int size) {
        this.number = number;
        this.size = size;
    }
}
