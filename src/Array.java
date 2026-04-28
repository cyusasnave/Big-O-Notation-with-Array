public class Array {
    private int[] items;
    private int count;

    public Array(int length) {
        items = new int[length];
    }

    // O(n)
    public void print() {
        for (int i = 0; i < count; i++)
            System.out.println(items[i]);
    }

    // O(n)
    public void insert(int item) {
        if (count == items.length) {
            int[] copy = new int[count * 2];
            for (int i = 0; i < count; i++)
                copy[i] = items[i];
            items = copy;
        }

        items[count++] = item;
    }

    // O(n)
    public void removeAt(int index) {
        if (index < 0 || index >= count)
            throw new IllegalArgumentException();
        for (int i = index; i < count; i++)
            items[i] = items[i + 1];
        count--;
    }

    // O(n)
    public int indexOf(int item) {
        for (int i = 0; i < count; i++)
            if (item == items[i]) return i;
        return -1;
    }

    public int length() {
        return count;
    }

    // O(1)
    public int get(int index) {
        if (index < 0 || index >= count)
            throw new IllegalArgumentException();
        return items[index];
    }

    // O(n)
    public int max() {
        int largest = items[0];
        for (int i = 0; i < count; i++)
            if (largest < items[i]) largest = items[i];
        return largest;
    }

    // O(n^2)
    public void intersect(Array other) {
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < other.length(); j++) {
                if (items[i] == other.get(j)) System.out.println(items[i]);
            }
        }
    }

    // O(n)
    public void reverse() {
        int[] reversedCopy = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            reversedCopy[count - 1 - i] = items[i];
        }
        items = reversedCopy;
    }

    // O(n)
    public void insertAt(int item, int index) {
        if (index < 0 || index >= count) throw new IllegalArgumentException();

        if (count == items.length) {
            int[] copy = new int[count * 2];
            for (int i = 0; i < count; i++)
                copy[i] = items[i];
            items = copy;
        }

        for (int i = count - 1; i >= index; i--) {
            items[i + 1] = items[i];
        }

        items[index] = item;
        count++;
    }
}
