class Customer {
    private String name;
    private Phone phone;

    public Customer(String name) {
        this.name = name;
    }

    public Phone getPhone() {
        return phone;
    }

    public boolean buyPhone(Phone newP) {
        if(newP==null) {
            return false; // telefon yok ortada
        }

        if(newP.getOwner()!=null) {
            return false; // sahibi var alamayız
        }

        if(this.phone!=null) {
            return false;
        }
    
        this.phone=newP;
        newP.setOwner(this);
        return true;
    }
}


class Phone {
    private String model;
    private Customer owner;

    public Phone(String model) {
        this.model = model;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }
}

Customer ali = new Customer("Ali");
Customer ayse = new Customer("Ayşe");
Phone p1 = new Phone("iPhone");

ali.buyPhone(p1);

public boolean transferPhone(Customer newOwner) {
    if(newOwner==null) {
        return false;
    }
    if(this.phone==null) {
        return false;
    }
    if(newOwner.getPhone()!=null) {
        return false;
    }
  
    newOwner.buyPhone(p1);
    p1.setOwner(newOwner);
    
    return true;
    
}