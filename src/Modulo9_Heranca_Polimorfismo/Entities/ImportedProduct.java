package Modulo9_Heranca_Polimorfismo.Entities;

public class ImportedProduct extends Product{

    private double custonsFee;

    public ImportedProduct() {super();}

    public ImportedProduct(String name, double price, double custonsFee) {
        super(name, price);
        this.custonsFee = custonsFee;
    }

    public double getCustonsFee() {
        return custonsFee;
    }

    public void setCustonsFee(double custonsFee) {
        this.custonsFee = custonsFee;
    }

    public double totalPrice(){
        return price + custonsFee;
    }

    @Override
    public String priceTag(){
        return  " $ " + String.format("%.2f", totalPrice()) + " (Customs fee: $ " + String.format("%.2f",custonsFee) + ")";
    }
}
