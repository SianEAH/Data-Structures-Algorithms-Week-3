/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queueapp;

/**
 *
 * @author siane
 */
public class MyQueue implements QueueInterface {
    //private data members
    private Node head, curr;
    private int size;
    
    //constructor
    public MyQueue () {
        head = null;
        size = 0;
        curr = null;
    }
    
    //checking if the queue is empty or not
    @Override
    public Object frontElement() {
        if (head == null) {
            return null;
        }else {
            return head.getElement(); //get the head element
        }
    }
    
    //setCurrent
    public void setCurrent(int index) {
        //set the current to the head (which is our start)
        curr = head;
        
        //For loop: for as long as there is something there, the loop continues until there's nothing else
        for(int i = 1; i < index; i++) {
            curr = curr.getNext(); //set curr to the next element
        }
    }
    
    //isEmtpty method
    @Override
    public boolean isEmpty() {
        if(size == 0) {
            return true;
        }else {
            return false;
        }
    }
    
    //size method
    @Override
    public int size() {
        return size;
    }
    
    //enqueue
    //create the Node object with the element
    //if list is empty, then the Node is the head
    //else move the pointer to the end of list
    //add Node object to the end
    //update the size counter!
    @Override
    public void enqueue(Object element) {
        //newNode Object
        Node newNode = new Node(element);
        
        //Checking if the head is null, if it is, set it to the newNode
        if(head == null) {
            head = newNode;
        }else {
            setCurrent(size); //otherwise setCurrent to the size
            curr.setNext(newNode); //set the next to the new node
        }
        size++; //update the size counter
        System.out.println("Element added: " + element);
    }
    
    //dequeue
    //remove the Node object at the head
    //return the object
    //update the size counter
    public Object dequeue() {
        if(head == null) {
            return null; //If the head is null, return null
        }
        
        Object removeElement = head.getElement(); //store it in a temporary object
        head = head.getNext(); //the head becomes the next one
        size--; //reduce the size
        System.out.println("Element deleted: " + removeElement);
        return removeElement; //return it
    }
    
    //toString method
    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer(); //create a StringBuffer
        Node tempNode = head; //assign a temporary node to the head

        while (tempNode != null) { //while the tempNode is not null, everything is added to the tempNode
            sb.append(tempNode).append(" ");
            tempNode = tempNode.getNext();
        }

        return sb.toString().trim(); //return our StringBuffer to String
    }
}