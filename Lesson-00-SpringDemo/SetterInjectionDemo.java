package edu.su.john.library;

import edu.su.john.library.model.Mobile;
import edu.su.john.library.model.Sim;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SetterInjectionDemo {
    public static void main(String[] args){
        ClassPathXmlApplicationContext context =  new ClassPathXmlApplicationContext("setterInjectionContext.xml");

        Mobile mb = context.getBean("myMobile",Mobile.class);
        System.out.println(mb);
        mb.getSim().browse();
        mb.getSim().call();
        context.close();
    }
}
