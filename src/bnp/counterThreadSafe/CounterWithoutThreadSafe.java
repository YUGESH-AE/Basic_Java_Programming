package bnp.counterThreadSafe;

public class CounterWithoutThreadSafe {

    private int count=0;

    public void increment(){
        this.count++;
    }

    public int getCount(){
        return count;
    }

    public void incrementCounter(){

        for(int i=0;i<10000;i++){
            increment();
        }
    }

    public static void main(String[] args) {

        try {
            CounterWithoutThreadSafe counter=new CounterWithoutThreadSafe();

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
