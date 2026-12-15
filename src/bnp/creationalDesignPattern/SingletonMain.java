package bnp.creationalDesignPattern;

public class SingletonMain {
public static void main(String[] args) {
        Singleton s1=Singleton.getInstance();
        System.out.println(s1.hashCode());
        Singleton s2=Singleton.getInstance();
        System.out.println(s2.hashCode());
    }
}

class Singleton{

    private static Singleton instance;

    private Singleton(){

    }

    public static synchronized Singleton getInstance(){
        if(instance==null){
            return instance=new Singleton();
        }
        return instance;
    }
}