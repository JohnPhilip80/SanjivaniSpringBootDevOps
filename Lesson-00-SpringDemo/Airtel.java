package edu.su.john.library.model;

public class Airtel implements Sim{

    @Override
    public void browse() {
        System.out.println("Browsing from Airtel!");
    }

    @Override
    public void call() {
        System.out.println("Calling from Airtel!");
    }

    @Override
    public String toString() {
        return " Airtel Sim";
    }
}
