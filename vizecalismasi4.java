public class Product{

    private String name;
    private double price;

    public Product(String name,double price){
        this.name=name;
        this.price=price;
    }
}

public class VendingMachine{
    private double cache=0.0;
    private int productCount;
    private Product product;

    public VendingMachine(Product p,int productCount) {

        this.product=p;
        this.productCount=productCount;

    }

    public booelan enterCoin(double amount){
        if(amount==0.10 || amount==0.25 || amount==0.50 || amount==1.00) {
            // bu değer girilebilir
            this.cache=+amount;
            return true;

        }
        return false;
        
    }


    public int buyProduct(){
        if(p.getPrice()<=this.cache) {
            // satın alabilir
            return productCount;
        }
                else return false ;
    }

}