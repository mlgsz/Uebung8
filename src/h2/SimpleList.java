package h2;

public class SimpleList {

    public Node head;

    public SimpleList() {

        this.head = new Node(Integer.MIN_VALUE);
        this.head.next = null;
    }

    public Node getFirst() {
        return this.head.next;
    }

    public Node getLast() {
        if (this.head.next == null) return null;
        Node cur = this.head.next;
        while (cur.next != null) {
            cur = cur.next;
        }
        return cur;
    }

    public void append(int newValue) {
        Node newNode = new Node(newValue);
        if (this.head.next == null) {

            this.head.next = newNode;
        } else {
            Node last = getLast();
            last.next = newNode;
        }
    }


    public Node findFirst(int value) {
        Node cur = this.head.next;
        while (cur != null) {
            if (cur.value == value) return cur;
            cur = cur.next;
        }
        return null;
    }

    public boolean insertAfter(int preValue, int newValue) {
        Node pre = findFirst(preValue);
        if (pre == null) return false;
        Node newNode = new Node(newValue);
        newNode.next = pre.next;
        pre.next = newNode;
        return true;
    }

    public boolean delete(int value) {
        Node prev = this.head;
        Node cur = this.head.next;
        while (cur != null) {
            if (cur.value == value) {

                prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node cur = this.head.next;
        boolean first = true;
        while (cur != null) {
            if (!first) sb.append(",");
            sb.append(cur.value);
            first = false;
            cur = cur.next;
        }
        return sb.toString();
    }
}
