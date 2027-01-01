package edu.su.john.library.model;

public class Jio implements Sim{

    @Override
    public void browse() {
        System.out.println("Browsing from Jio!");
    }

    @Override
    public void call() {
        System.out.println("Calling from Jio!");
    }

    @Override
    public String toString() {
        return " Jio Sim";
    }
}
