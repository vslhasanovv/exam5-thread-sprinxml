package com.example.exam5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class Exam5Application {

    public static void main(String[] args) {
        // Task16
        Thread  t1 = new Thread(new MyRunnable());
        t1.start();

        // Task17
        MyThread t2 = new MyThread();
        t2.start();

        // Task18

        MaxAlgorithm numbers = new MaxAlgorithm();
        numbers.findMax();

        // Task19
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");
        Car car = (Car) context.getBean("car");
        car.showBrand();

        // Task20

        ApplicationContext context2 =
                new ClassPathXmlApplicationContext("spring20.xml");
        CarDI car2 = (CarDI) context2.getBean("carDI");
        car2.drive();
    }
}
