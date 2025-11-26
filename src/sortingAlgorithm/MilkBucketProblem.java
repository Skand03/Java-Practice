package sortingAlgorithm;


class Bucket{
    int milk=0;

    synchronized void productMilk(){
        while(milk==1){
            try{
                wait();
            }catch(Exception e){
                System.out.println(e.getMessage());
            }


        }
        milk=1;
        System.out.println("Milkman produced milk.");
        notify();

    }

    synchronized void consumerMilk(){
        while(milk==0){
            try{
                wait();
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
        milk=0;
        System.out.println("Customer consumed milk.");
        notify();
    }
}

class Producer extends Thread{
    Bucket b;

    Producer(Bucket b){
        this.b=b;
    }

    public void run(){
        for(int i=0;i<5;i++){
            b.productMilk();
        }
    }
}

class Consumer extends Thread{
    Bucket b;
    Consumer(Bucket b){
        this.b=b;
    }

    public void run(){
        for(int i=0;i<5;i++){
            b.consumerMilk();
        }
    }
}

public class MilkBucketProblem {
    public static void main(String[] args) {
    Bucket b=new Bucket();
    Producer p=new Producer(b);
    Consumer c=new Consumer(b);

    p.start();
    c.start();
    }
}
