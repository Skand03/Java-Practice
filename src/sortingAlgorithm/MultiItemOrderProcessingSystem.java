package sortingAlgorithm;

class Warehouse{
   final int capacity=5;
    String[] buffer = new  String[capacity];
    int count = 0;
    int in;
    int out;

    synchronized void produce(String item){
        while(count==capacity){
            try {
                wait();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        buffer[in]=item;
        in = (in+1)%capacity;
        count++;

        System.out.println("Producer produced " + item + "|| buffer size " + count);
        notifyAll();
    }

    synchronized void consume(){
        while(count==0){
            try {
                wait();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        String item = buffer[out];
        out = (out+1)%capacity;

        System.out.println("Consumer consumed " + item + "|| buffer size " + count);
        notifyAll();
    }
}

class Producers extends Thread {
    Warehouse w;

    Producers(Warehouse w) {
        this.w = w;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            w.produce("Item" + i);
        }
    }
}

class Consumers extends Thread {
    Warehouse w;

    Consumers(Warehouse w) {
        this.w = w;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            w.consume();
        }
    }
}

public class MultiItemOrderProcessingSystem {
    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse();

        Producers p = new Producers(warehouse);
        Consumers c = new Consumers(warehouse);

        p.start();
        c.start();
    }
}

