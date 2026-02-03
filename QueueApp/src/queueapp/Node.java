/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queueapp;

/**
 *
 * @author siane
 */
public class Node {
    //private data members
    protected Object element;
    protected Node next;
    
    //constructors
    //empty
    public Node() {
    }
    
    //element & node
    public Node(Object element, Node next) {
        this.element = element;
        this.next = next;
    }
    
    //just element
    public Node(Object element) {
        this.element = element;
    }
    
    //setters: one for each input
    public void setElement(Object element) {
        this.element = element;
    }

    public void setNext(Node next) {
        this.next = next;
    }
    
    //getters: one for each output
    public Object getElement() {
        return element;
    }

    public Node getNext() {
        return next;
    }
    
    //My other methods
    public String toString() {
        return element.toString();
    }
}
