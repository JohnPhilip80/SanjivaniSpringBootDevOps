package edu.su.john.phone;

import edu.su.john.library.LibraryInfo;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Demo {

    public static void main(String[] args){

        /*Mobile m1 = new Mobile("Apple","IPhone 18 ProMax",new Jio());
        Mobile m2 = new Mobile("Samsung","S26",new Jio());
        Mobile m3 = new Mobile("Motorola","Edge 6",new VI());

        m1.getSim().browse();
        m1.getSim().call();

        m2.getSim().browse();
        m2.getSim().call();
         */

        // 1. Start the Spring container
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // 2. Ask the container for the object (we never wrote "new LibraryInfo()")
        Sim sim = context.getBean("mobileSim", Sim.class);
        Mobile mb = new Mobile("Samsung","S24",sim);
        // 3. Use the object
        mb.getSim().browse();
        mb.getSim().call();

        // 4. Close the container
        context.close();
    }
}
