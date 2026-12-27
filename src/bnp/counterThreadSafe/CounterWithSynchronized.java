package bnp.counterThreadSafe;

public class CounterWithSynchronized {

    private int count=0;

    public synchronized void increment(){
        this.count++;
    }

    public synchronized int getCount(){
        return count;
    }

    public synchronized void incrementCounter(){

        for(int i=0;i<10000;i++){
            increment();
        }
    }

    public static void main(String[] args) {

        try {
            CounterWithSynchronized counter = new CounterWithSynchronized();

            Thread t1 = new Thread(() -> counter.incrementCounter(), "Thread-1");
            Thread t2 = new Thread(() -> counter.incrementCounter(), "Thread-2");

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            System.out.println(counter.getCount());
        } catch (Exception e) {
            System.out.println(e.getCause());
        }
    }
}
