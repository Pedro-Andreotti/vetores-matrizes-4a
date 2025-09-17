package application.lista;

public class ListaSimples {
    private Node head;
    private int size;

    public ListaSimples() {
        this.head = null;
        this.size = 0;
    }

    public void add(String value){
        Node node = new Node(value);

        if(this.head == null){
            this.head = node;
        }else{
            Node actual = this.head;
            while(actual.getNext() != null){
                actual = actual.getNext();
            }
            actual.setNext(node);
        }
        this.size++;
    }

    public void remove(int index){
        if(this.head == null || index < 0 || index >= this.size){
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        if(index == 0){
            this.head = this.head.getNext();
        }else{
            Node actual = this.head;
            Node previous = null;
            for (int i = 0; i < index; i++) {
                previous = actual;
                actual = actual.getNext();
            }
            previous.setNext(actual.getNext());
        }
        this.size--;
    }

    @Override
    public String toString() {
        String result = "";
        if(this.head != null){
            Node actual = this.head;
            do {
                result += actual.getValue() + " ";
                actual = actual.getNext();
            }
             while (actual != null);
        }
        return result;
    }
}


