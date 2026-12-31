package edu.su.john.library;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class FirstSpringApp {
    public static void main(String[] args) {
        // 1. Start the Spring container
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // 2. Ask the container for the object (we never wrote "new LibraryInfo()")
        LibraryInfo info = context.getBean("libraryInfo", LibraryInfo.class);

        // 3. Use the object
        System.out.println(info.getWelcomeMessage());

        // 4. Close the container
        context.close();
    }
}
