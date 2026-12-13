package problems.elevator;

public record Floor(int number) implements Comparable<Floor> {
    @Override
    public int compareTo(Floor o) {
        return Integer.compare(this.number, o.number);
    }

    @Override
    public String toString() {
        return "Floor{" + +number + '}';
    }
}
