public class LockerRoom {
    private Locker[] lockers;
    private int count=0;
    private int capacity;

    public String addLocker(int size) {
        if (size < 1 || size > 100) return "Error: a locker size must be 1-100";
        if (this.count == this.capacity) return "Error: a locker room is full";
        this.lockers[count] = new Locker(this.count, size);
        this.count++;
        return String.format("Locker %d (%d l): free", count, size);
    }

    public String put(Student student) {
        int bagSize = student.getBagSize();
        if (bagSize < 1 || bagSize > 100) return "Error: a bag must have 1-100 l";
        int leastAvailableIndex = -1;
        int leastAvailableSize = -1;
        for (int i=0; i<this.count; i++) {
            if (bagSize <= this.lockers[i].getSize() && this.lockers[i].isFree() && leastAvailableIndex==-1) {
                leastAvailableIndex = i;
                leastAvailableSize = this.lockers[i].getSize();
            }
            if (bagSize <= this.lockers[i].getSize() && this.lockers[i].isFree() && leastAvailableSize > this.lockers[i].getSize()) {
                leastAvailableIndex = i;
                leastAvailableSize = this.lockers[i].getSize();
            }
//            if (leastAvailableSize==bagSize) break; Not guaranteed that the student does not already have a locker :<
            if (this.lockers[i].getOwner()!=null){
                if (this.lockers[i].getOwner().getName().equals(student.getName())) return String.format("Error: %s already has a locker", student.getName());
            }
        }
        if (leastAvailableIndex==-1) return String.format("Error: no free locker for %s", student.getName());
        this.lockers[leastAvailableIndex].put(student);
        return String.format("%s -> locker %d (%d l)", student.getName(), leastAvailableIndex+1, leastAvailableSize);
    }

    public int find(String name) {
        for (int i=0; i<this.count; i++) {
            if (this.lockers[i].getOwner() == null) continue;
            if (this.lockers[i].getOwner().getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    public String take(String name) {
        int index = find(name);
        if (index == -1) {
            return String.format("Error: %s has no locker", name);
        }
        this.lockers[index].take();
        return String.format("%s took the bag from locker %d", name, index+1);
    }

    public String where(String name) {
        int index = find(name);
        if (index == -1) {
            return String.format("Error: %s has no locker", name);
        }
        return String.format("%s: locker %d", name, index+1);
    }

    public String status() {
        String result = "";
        for (int i = 0; i < this.capacity; i++) {
            if (i >= this.count) {
                result = result + String.format("Locker %d is not built yet%n", i + 1);
                continue;
            }
            if (this.lockers[i].isFree()) {
                result = result + String.format("Locker %d (%d l): free%n", i + 1, this.lockers[i].getSize());
            } else {
                result = result + String.format("Locker %d (%d l): %s, bag %d l%n", i + 1, this.lockers[i].getSize(), this.lockers[i].getOwner().getName(), this.lockers[i].getOwner().getBagSize());
            }
        }
        return result;
    }

    public String report() {
        String result = "";
        int occupied = 0;
        int free = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int semiOccupiedVolume = 0; // TBR: emptyOccupiedVolume may or may not be more or less comprehensible tbh
        for (int i=0; i < this.capacity; i++) {
            if (i >= this.count) {
                result = result + String.format("Locker %d is not built yet%n", i+1);
                continue;
            }
            if (this.lockers[i].isFree()) {
                free++;
                freeVolume += this.lockers[i].getSize();
                result = result + String.format("Locker %d (%d l): free%n", i+1, this.lockers[i].getSize());
            }
            else {
                occupied++;
                occupiedVolume += this.lockers[i].getSize();
                semiOccupiedVolume += this.lockers[i].getEmptySpace();
                result = result + String.format("Locker %d (%d l): %s, bag %d l, empty %s l%n", i+1, this.lockers[i].getSize(), this.lockers[i].getOwner().getName(), this.lockers[i].getOwner().getBagSize(), this.lockers[i].getEmptySpace());
            }
        }
        result = result + String.format("Occupied lockers: %s of %s%nFree volume: %s l%n Occupied volume: %s (bags %s l, empty %s l)%n", occupied, occupied+free, freeVolume, occupiedVolume, occupiedVolume-semiOccupiedVolume, semiOccupiedVolume);
        return result;
    }

    public LockerRoom() {

    }

    public void setCapacity(int capacity) {
        this.lockers = new Locker[capacity];
        this.capacity = capacity;
    }

    public LockerRoom(int capacity) {
        this.lockers = new Locker[capacity];
        this.capacity = capacity;
    }
}
