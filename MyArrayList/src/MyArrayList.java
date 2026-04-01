public class MyArrayList {
    private ArrayNode head;
    private ArrayNode tail;
    private final int BLOCK_SIZE = 5;
    private int totalSize;

    public MyArrayList() {
        this.head = new ArrayNode(BLOCK_SIZE);
        this.tail = head;
        this.totalSize = 0;
    }
    public int size() {
        return totalSize;
    }
    public int capacity() {
        int blocksCount = 0;
        ArrayNode current = head;
        while (current != null) {
            blocksCount++;
            current = current.next;
        }
        return blocksCount * BLOCK_SIZE;
    }
    public void add(Object value) {
        if (tail.count == BLOCK_SIZE) {
            ArrayNode newNode = new ArrayNode(BLOCK_SIZE);
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        tail.data[tail.count] = value;
        tail.count++;
        totalSize++;
    }
    public void addFirst(Object value) {
        addAt(0, value);
    }
    public void addAt(int index, Object value) {
        if (index == totalSize) {
            add(value);
            return;
        }
        add(null);
        for (int i = totalSize - 1; i > index; i--) {
            set(i, get(i - 1));
        }
        set(index, value);
    }
    public Object get(int index) {
        ArrayNode current = head;
        int relativeIndex = index;
        while (relativeIndex >= current.count) {
            relativeIndex -= current.count;
            current = current.next;
        }
        return current.data[relativeIndex];
    }
    private void set(int index, Object value) {
        ArrayNode current = head;
        int relativeIndex = index;

        while (relativeIndex >= current.count) {
            relativeIndex -= current.count;
            current = current.next;
        }
        current.data[relativeIndex] = value;
    }
    public void remove(int index) {
        for (int i = index; i < totalSize - 1; i++) {
            set(i, get(i + 1));
        }
        tail.count--;
        totalSize--;

        if (tail.count == 0 && tail != head) {
            tail = tail.prev;
            tail.next = null;
        }
    }
    public void clear() {
        head = new ArrayNode(BLOCK_SIZE);
        tail = head;
        totalSize = 0;
    }
    public void print() {
        System.out.print("List: [ ");
        for (int i = 0; i < totalSize; i++) {
            System.out.print(get(i) + " ");
        }
        System.out.println("] (Size: " + size() + ", Capacity: " + capacity() + ")");
    }
}