package com.example.patterns.phase1.api;

public interface Queue<E> {
    // return size of the queue
    int size();

    // return empty status
    boolean isEmpty();

    // add element e to rear of the queue
    void enqueue(E e);

    // retrieve the first element from queue ( null if empty)
    E first();

    // dequeue and retrieve the first element from queue(null if empty)
    E dequeue();

}
