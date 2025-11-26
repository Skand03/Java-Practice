package sortingAlgorithm;


class Products{
    String productName;
    int stock;

    Products(String productName, int stock) {
        this.productName = productName;
        this.stock = stock;
    }

    synchronized void buyProduct(String customerName,int qty){
        if(stock>=qty){
            System.out.println("Purchase successful for " + customerName);
            stock -= qty;
            System.out.println("Remaining stock of " + productName + ": " + stock);
        } else {
            System.out.println("Purchase FAILED for " + customerName + " (Not enough stock!)");
        }

    }

    void showStock(){
        System.out.println("Total Stock : " + stock);
    }
}


class Inventory{
    Products[] p;

    Inventory(Products[] p){
        this.p = p;
    }

    Products getProductByName(String pname){
        for(int i=0;i<p.length;i++){
            if(p[i].productName.equalsIgnoreCase(pname)){
                return p[i];
            }
        }
        return null;
    }
}

class CustomersThread extends Thread{
    Inventory inventory;
    String customerName;
    String productsName;
    int qty;

    CustomersThread(Inventory inventory, String customerName,String productsName ,int qty){
        this.inventory = inventory;
        this.customerName = customerName;
        this.qty = qty;
        this.productsName = productsName;
    }

    public void run(){
        Products p = inventory.getProductByName(productsName);

        if(p==null){
            System.out.println("Product Not Found " + productsName);
        }else{
            p.buyProduct(customerName,qty);
        }
    }
}

public class MultiProductInventory {
    public static void main(String[] args) {
    Products[] p = {
            new Products("T-shirt",10),
            new Products("Pants",20),
            new Products("Tie",5),
            new Products("Shoes",8),
    };

    Inventory inventory = new Inventory(p);
        CustomersThread ct1 = new CustomersThread(inventory, "Skand","Pants", 5);
        CustomersThread ct2 = new CustomersThread(inventory, "Radhe","T-shirt", 3);
        CustomersThread ct3 = new CustomersThread(inventory, "Krishna","Tie", 1);
        CustomersThread ct4 = new CustomersThread(inventory, "Jai ho","Shoes", 6);

        ct1.start();
        ct2.start();
        ct3.start();
        ct4.start();
    }
}
