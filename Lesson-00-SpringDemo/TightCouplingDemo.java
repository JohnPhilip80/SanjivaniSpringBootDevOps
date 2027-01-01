package edu.su.john.library;

import edu.su.john.library.model.Airtel;
import edu.su.john.library.model.Jio;
import edu.su.john.library.model.Mobile;

public class TightCouplingDemo {
    public static void main(String[] args){
        Mobile mb1 = new Mobile();
        mb1.setBrand("Apple");
        mb1.setModel("IPhone 16");
        mb1.setSim(new Airtel());
        mb1.getSim().browse();
        mb1.getSim().call();

        Mobile mb2 = new Mobile("Samsung","S26",new Jio());
        mb2.getSim().browse();
        mb2.getSim().call();
    }
}
