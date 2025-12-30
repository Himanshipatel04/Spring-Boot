package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context =  new ClassPathXmlApplicationContext("spring.xml");
        //Dev obj = context.getBean(Dev.class);
        //we can also use Dev obj = (Dev) context.getBean("dev"); because we have added id attribute over there
        // the getBean returns u an object type so we have to manually typecast it
        Dev obj = (Dev) context.getBean("dev");

        obj.build();




//        obj.setAge(10);
//        System.out.println(obj.getAge());
//        obj.age = 10;
//        obj.build();


    }
}
