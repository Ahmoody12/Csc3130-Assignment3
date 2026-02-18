public class SLList {
    SLNode head = null;

    public void addy(Song s) {
        SLNode newNode = new SLNode(s);
        if (head == null) {
            head = newNode;
            return;
        }
        SLNode now = head;
        while (now.next != null) {
            now = now.next;
        }
        now.next = newNode;
    }

    public void removy(int pos) {
        if (pos == 0) {
            head = head.next;
            return;
        }
        SLNode now = head;
        for (int i = 0; i < pos - 1; i++) {
            now = now.next;
        }
        now.next = now.next.next;
    }

    public String toString() {
        String outcome ;
        SLNode now = head;
        while (now != null) {
            outcome += now.data + "\n";
            now = now.next;
        }
        return outcome;
    }
}
