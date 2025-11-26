package sortingAlgorithm;

class Product{
    String prodName;
    int stock;

    Product(String prodName, int stock){
        this.prodName = prodName;
        this.stock = stock;
    }

    synchronized void buyProduct(String custName,int qty){
        System.out.println("Product name : " + prodName);

        if(stock>=qty){
            System.out.println("Purchase successful for " + custName);
            stock -= qty;
            System.out.println("Remaining Stock: " + stock);
        }else{
            System.out.println("Purchase FAILED for " + custName + ". Not enough stock!");
        }
    }

    void showStock(){
        System.out.println("Current Stock of " + prodName + ": " + stock);
    }
}

class CustomerThread extends Thread{
    Product p;
    int qty;
    String custName;
    CustomerThread(Product p, int qty, String custName)
    {
        this.p = p;
        this.qty = qty;
        this.custName = custName;
    }

    public void run(){
        p.buyProduct(custName,qty);
    }
}


public class InventoryStockManagement {
    public static void main(String[] args) {
        Product p = new Product("Paint",50);
        Product s = new Product("Shirt",10);
        Product t = new Product("Tie",5);
        CustomerThread ct1 = new CustomerThread(p,1,"Skand");
        CustomerThread ct2 = new CustomerThread(s,5,"Radhe");
        CustomerThread ct3 = new CustomerThread(t,1,"Deepak");

        ct1.start();
        ct2.start();
        ct3.start();

    }
}
