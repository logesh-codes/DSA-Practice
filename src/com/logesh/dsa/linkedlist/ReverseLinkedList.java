package com.logesh.dsa.linkedlist;

public class ReverseLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.next = third;

        Node head = first;

        Node prev = null;
        Node current = head;
        Node next = null;

        // Reverse the linked list
        while (current != null) {
            next = current.next;    // Save the next node
            current.next = prev;    // Reverse the current link
            prev = current;         // Move prev forward
            current = next;         // Move current forward
        }

        head = prev;
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}