package bnp.counterThreadSafe;

import java.util.concurrent.locks.ReentrantLock;

public class CounterWithLock {

    private int count=0;
    private final ReentrantLock lock=new ReentrantLock();

    public void increment(){
        lock.lock();
        try {
            this.count++;
        }finally {
            lock.unlock();
        }

    }

    public int getCount(){
        lock.lock();
        try {
            return count;
        }
       finally {
            lock.unlock();
        }
    }

    public void incrementCounter(){

        for(int i=0;i<10000;i++){
            increment();
        }
    }

    public static void main(String[] args) {

        try {
            CounterWithLock counter=new CounterWithLock();

            Thread t1=new Thread(()-> counter.incrementCounter(),"Thread-1");
            Thread t2=new Thread(()-> counter.incrementCounter(),"Thread-2");

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            System.out.println(counter.getCount());
        }catch (Exception e){
            System.out.println(e.getCause());
        }

    }
}
