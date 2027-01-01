package edu.su.john.library.model;

public class VI implements Sim{
    @Override
    public void browse() {
        System.out.println("Browsing from VI!");
    }

    @Override
    public void call() {
        System.out.println("Calling from VI!");
    }

    @Override
    public String toString() {
        return " VI Sim";
    }
}
