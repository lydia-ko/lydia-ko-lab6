import java.util.*;

public class ThingList {

    // the node class creates the first node in the linked list!
    private class Node {
        // data is the name of my linked list
        Thing data;
        // you need a next pointer for any node in the linked list
        Node next;

        public Node (Thing data) {
            // this is the start of the linked list!
            this.data = data;
            // the next pointer for the first node would always point to null
            this.next = null;
        }
    }
        // set the head in the linked list;
        private Node head; 

        public ThingList() {
            head = null;
        }

        public void addThing(Thing t) {
            // this is how you add a node at the start of a linked list
            // set the new node to point to the current head, and set it as the new head as well
            Node newNode = new Node(t);
            newNode.next = head;
            head = newNode;
        }

        // prints out each thing in the data (linked list).
        public void printAll() {
            // you know that you are at the end of the linked list when the node is null
            for (Node current = head; current != null; current = current.next) {
                System.out.println(current.data);
            }
        }

        // iterate through each node, make a decision whether it should turn, increment the "step"
        public void moveAll(Random rand) {
            for (Node current = head; current != null; current = current.next) {
                current.data.maybeTurn(rand);
                current.data.step();
            }
        }
    
}
