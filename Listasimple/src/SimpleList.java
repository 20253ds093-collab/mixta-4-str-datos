public class SimpleList {
    public Node head;

    public SimpleList() {
        head = null;
    }

    public void insertAtStart(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        this.head = newNode;
    }

    public void insertAtlast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node aux = head;
            while (aux.next != null) {
                aux = aux.next;
            }
            aux.next = newNode;
        }
    }

    public void showList() {
        Node aux = this.head;
        while (aux != null) {
            System.out.print(aux.data + " ");
            aux = aux.next;
        }
        System.out.println();
    }

    // contar nodos
    public int contar() {
        int total = 0;
        Node aux = this.head;
        while (aux != null) {
            total++;
            aux = aux.next;
        }
        return total;
    }

    // buscar elementoo
    public boolean buscar(int dato) {
        Node aux = this.head;
        while (aux != null) {
            if (aux.data == dato) {
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    // dato mayor
    public int mayor() {
        if (this.head == null) {
            return 0;
        }
        Node aux = this.head;
        int max = aux.data;
        while (aux != null) {
            if (aux.data > max) {
                max = aux.data;
            }
            aux = aux.next;
        }
        return max;
    }
}