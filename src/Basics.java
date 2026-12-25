import java.awt.print.Book;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Basics {

    public static void main(String[] args) throws InterruptedException {

//        Predicate<Integer>predicate=salary->salary>5000;
//
//        System.out.println(predicate.test(1000));
//
//        Function<String,Integer>function=s->s.length();
//        System.out.println(function.apply("vadivazhaki"));
//
//        Consumer<String>consumer=s-> System.out.println(s);
//        consumer.accept("vadivazhaki");
//
//        Supplier<String>supplier=()->"vadivazhaki";
//
//        System.out.println(supplier.get());

        Booking booking=new Booking();

        Thread t1=new Thread(booking::book,"Thread-1");
        Thread t2=new Thread(booking::book,"Thread-2");

        t1.start();
        t2.start();




    }


}


class Booking{

    int available=1;

    public synchronized void book(){
        if(available>0){
            System.out.println(Thread.currentThread().getName()+"- room Booked successfully");
            available--;
        }else {
            System.out.println("No rooms avilable");
        }
    }
}


