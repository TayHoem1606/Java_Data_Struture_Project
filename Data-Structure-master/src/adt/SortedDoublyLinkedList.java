package adt;

import java.util.Iterator;

public class SortedDoublyLinkedList<T extends Comparable<T>> implements SortedListInterface<T>, Iterable<T> {

    private Node firstNode;
    private Node lastNode;
    private int numberOfEntries;

    public SortedDoublyLinkedList() {
        firstNode = null;
        numberOfEntries = 0;
    }

    @Override
    public boolean add(T newEntry) {    //newEntry = Ali
        Node newNode = new Node(newEntry);   //newNode = Ali
        Node currentNode = firstNode;     //currentNode = null 
        Node nodeBefore = null;

        while (currentNode != null && newEntry.compareTo(currentNode.data) > 0) {  //return false
            nodeBefore = currentNode;
            currentNode = currentNode.next;
        }  //find position

        if (isEmpty() || (nodeBefore == null)) {   //add in the beginning
            newNode.next = firstNode;
            if (firstNode != null) {
                firstNode.previous = newNode;
            }
            firstNode = newNode;
        } else {
            newNode.next = currentNode;
            newNode.previous = nodeBefore;
            nodeBefore.next = newNode;
            if (currentNode != null) {
                currentNode.previous = newNode;
            }
        }
        this.numberOfEntries++;
        return true;
    }

    @Override
    public boolean remove(T entry) {

        if (isEmpty()) {
            return false;
        }

        Node currentNode = firstNode;

        //find the data
        while (currentNode != null && !currentNode.data.equals(entry)) {
            currentNode = currentNode.next;
        }

        if (currentNode == null) { //check is it inside the list 
            return false;
        }

        if (currentNode.previous != null) { //remove the node 
            currentNode.previous.next = currentNode.next;
        } else {   //delete the first node in the list 
            firstNode = currentNode.next;
        }

        if (currentNode.next != null) { //update the previous pointer for the next node
            currentNode.next.previous = currentNode.previous;
        }

        numberOfEntries--;
        return true;
    }

    @Override
    public void clear() {
        firstNode = null;
        numberOfEntries = 0;
    }

    @Override

    public SortedListInterface<T> search(T data) {
        SortedListInterface<T> matches = new SortedDoublyLinkedList<>();

        Node current = firstNode;

        while (current != null) {
            if (current.data.equals(data)) {
                matches.add(current.data); // Add the matching data to the list
            }
            current = current.next;
        }

        return matches; // Return the list of matches
    }

    @Override
    public boolean List() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean amend(T oldEntry, T newEntry) {
        if (isEmpty()) {
            return false;
        }

        Node currentNode = firstNode;

        // Find the node with the oldEntry
        while (currentNode != null && !currentNode.data.equals(oldEntry)) {
            currentNode = currentNode.next;
        }

        // If oldEntry is found
        if (currentNode != null) {
            // Remove the node with the oldEntry
            if (currentNode.previous != null) {
                currentNode.previous.next = currentNode.next;
            } else {
                firstNode = currentNode.next;
            }

            if (currentNode.next != null) {
                currentNode.next.previous = currentNode.previous;
            }

            // Reposition the updated entry
            Node newNode = new Node(newEntry);
            Node tempNode = firstNode;
            Node prevNode = null;

            // Traverse to the correct position to reinsert
            while (tempNode != null && newEntry.compareTo(tempNode.data) > 0) {
                prevNode = tempNode;
                tempNode = tempNode.next;
            }

            // Insert the updated entry in the correct position
            if (prevNode == null) {
                // Insert at the beginning
                newNode.next = firstNode;
                if (firstNode != null) {
                    firstNode.previous = newNode;
                }
                firstNode = newNode;
            } else {
                newNode.next = tempNode;
                newNode.previous = prevNode;
                prevNode.next = newNode;
                if (tempNode != null) {
                    tempNode.previous = newNode;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean merge(T existData, T newData) {
        boolean isSuccessful = false;
        Node currentNode = firstNode;
        Node nodeBefore = null;

        while (currentNode.data != existData) {  //return false
            nodeBefore = currentNode;
            currentNode = currentNode.next;
        }  //find position
//        while (currentNode != null && newEntry.compareTo(currentNode.data) > 0) {  //return false
//            nodeBefore = currentNode;
//            currentNode = currentNode.next;
//        }  //find position

        if (newData != null) {
            //remove the current data from the position
            currentNode.previous.next = currentNode.next;
            currentNode.next.previous = currentNode.previous;

            //refind the position and add back in 
            add(newData);

        }

        return isSuccessful;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= numberOfEntries) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        Node currentNode = firstNode;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }
        return currentNode.data;
    }

    @Override
    public boolean isEmpty() {
        return (firstNode == null);
    }

    @Override
    public String toString() {
        String output = "";
        Node currentNode = firstNode;
        while (currentNode != null) {
            output += currentNode.data + "\n";
            currentNode = currentNode.next;
        }
        return output;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node currentNode = firstNode;

            @Override
            public boolean hasNext() {
                return currentNode != null;
            }

            @Override
            public T next() {
                if (currentNode == null) {
                    throw new UnsupportedOperationException("Not supported yet.");
                }
                T data = currentNode.data;
                currentNode = currentNode.next;
                return data;
            }
        };
    }

    @Override
    public int size() {
        return numberOfEntries;
    }

    private class Node {

        private T data;
        private Node next;
        private Node previous;

        private Node(T data) {
            this.data = data;
            next = null;
            previous = null;
        }

        private Node(T data, Node next, Node prevNode) {
            this.data = data;
            this.next = next;
            this.previous = prevNode;
        }

    }

}
