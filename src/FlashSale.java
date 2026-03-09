import java.util.*;

class FlashSale {

    static HashMap<String,Integer> stock = new HashMap<>();

    static void addProduct(String id,int quantity){
        stock.put(id,quantity);
    }

    static void purchase(String id){

        int s = stock.get(id);

        if(s>0){
            stock.put(id,s-1);
            System.out.println("Purchase Success. Remaining "+(s-1));
        }else{
            System.out.println("Out of Stock");
        }
    }

    public static void main(String[] args){

        addProduct("IPHONE15",3);

        purchase("IPHONE15");
        purchase("IPHONE15");
        purchase("IPHONE15");
        purchase("IPHONE15");
    }
}