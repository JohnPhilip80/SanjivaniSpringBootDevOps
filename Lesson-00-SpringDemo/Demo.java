package edu.su.john.library;

import edu.su.john.library.model.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Demo {
    public static void main(String[] args){
        System.out.println("Welcome to Sanjivani Library");
        Book bk1 = new Book();
        bk1.setId(1001);
        bk1.setTitle("C++ Programming");
        bk1.setAuthor("Yashwant Kanitkar");
        bk1.setAvailable(true);

        Book bk2 = new Book(1001,"Java Advanced","Balagurusamy",true);

        System.out.println(bk1);
        System.out.println(bk2);

    }
}
