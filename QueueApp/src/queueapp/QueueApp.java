/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queueapp;

/**
 *
 * @author siane
 */
public class QueueApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Create an instance of MyQueue
        MyQueue myq = new MyQueue();
        
        //Adding an element
        myq.enqueue(12);
        myq.enqueue(7);
        
        //Print the queue
        System.out.println("Queue: " + myq);
        
        //Check it's size
        System.out.println("Size: " + myq.size());
        
        //What is the front element
        System.out.println("Front Element: " + myq.frontElement());
        
        //Subtracting an element
        myq.dequeue();
        System.out.println("Queue: " + myq);
        
        //Check it's size
        System.out.println("Size: " + myq.size());
        
        //What is the front element
        System.out.println("Front Element: " + myq.frontElement());
        
        myq.dequeue();
        System.out.println("Queue: " + myq); //Check the queue
        
        //Check it's size
        System.out.println("Size: " + myq.size());
        
        //What is the front element
        System.out.println("Front Element: " + myq.frontElement());
        
        //Check if it's empty
        System.out.println("Is our queue empty?: " + myq.isEmpty());
    }
}
