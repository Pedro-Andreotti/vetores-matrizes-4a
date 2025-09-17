package application.lista;

public class Node {
    private String value;
    private Node next;

    public String getValue() {
        return value;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public Node getNext() {
        return this.next;
    }

    public Node(String value) {
        this.value = value;
        this.next = null;
    }
}
