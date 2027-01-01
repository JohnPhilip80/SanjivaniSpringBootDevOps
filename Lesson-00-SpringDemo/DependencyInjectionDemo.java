package edu.su.john.library;

import edu.su.john.library.model.Mobile;
import edu.su.john.library.model.Sim;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DependencyInjectionDemo {
    public static void main(String[] args){
        // 1. Start the Spring container
        ClassPathXmlApplicationContext context =  new ClassPathXmlApplicationContext("applicationContext.xml");

        // 2. Ask the container for the object (we never wrote "new Sim()")
        Mobile mb = new Mobile("Samsung","S24",context.getBean("mobileSim", Sim.class));
        // 3. Use the object
        mb.getSim().browse();
        mb.getSim().call();

        // 4. Close the container
        context.close();
    }
}
