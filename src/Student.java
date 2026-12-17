public class Student {
    private String name;
    private int bagSize;

    public void setBagSize(int bagSize) {
        this.bagSize = bagSize;
    }

    public int getBagSize() {
        return this.bagSize;
    }

    public String getName() {
        return this.name;
    }

    public Student(String name, int bagSize) {
        this.name = name;
        this.bagSize = bagSize;
    }
}
