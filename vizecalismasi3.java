public class Customer{
    private String email;
    private int telNo;
    private Purcashe[] purcashes; // satın alımlar dizisi
    private int purcasheCount;

    public Customer(String email, int telNo,int purcasheCount ) {
        this.email=email;
        this.telNo=telNo;
        this.purcasheCount=purcasheCount;
    }

    public void  purcasheProduct(Product new, int purcasheCount){ // ürünü satın al
        int i=0
        while(i<purcasheCount && purcashes[i]!=null){
            i++;
        }
        if(purcashes[i]==null) {
            purcashes[i]=new;
        }
        if(i=purcasheCount){ // ekleyecek yer yok
            Purcashe[] newPurchashes= new Purcashe[purcasheCount++];
            newPurchashes[i+1]=new;
        }
    }

    public int findTotalSpend(){
        int sum=0;
        for(i=0;i<purcasheCount;i++){
            sum=sum+purcashes[i];
        }

    }
}
