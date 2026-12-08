package Modulo9_Heranca_Polimorfismo;

import Modulo9_Heranca_Polimorfismo.Entities.ImportedProduct;
import Modulo9_Heranca_Polimorfismo.Entities.Product;
import Modulo9_Heranca_Polimorfismo.Entities.UsedProduct;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio_Product_143 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        DateTimeFormatter ft1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        List<Product> lista = new ArrayList<>();

        System.out.print("Entre com o numero de produtos: ");
        int n = sc.nextInt();

        for(int i= 1; i <= n; i ++){

            System.out.println("dados do #" + i + " produto:");

            System.out.print("Comun, Usado ou importado (c/u/i)? ");
            char cui = sc.next().charAt(0);

            if(cui == 'c'){
                System.out.print("Name: ");
                sc.nextLine();
                String name = sc.nextLine();


                System.out.print("Price: ");
                double price = sc.nextDouble();

                lista.add(new Product(name, price));

            }else if(cui == 'u'){
                System.out.print("Name: ");
                sc.nextLine();
                String name = sc.nextLine();


                System.out.print("Price: ");
                double price = sc.nextDouble();

                System.out.print("Manufacture date (DD/MM/YYYY): ");
                LocalDate manufactureDate = LocalDate.parse(sc.next(), ft1);

                lista.add(new UsedProduct(name, price, manufactureDate));

            }else{
                System.out.print("Name: ");
                sc.nextLine();
                String name = sc.nextLine();


                System.out.print("Price: ");
                double price = sc.nextDouble();

                System.out.print("Customs fee: ");
                double customsfee = sc.nextDouble();

                lista.add(new ImportedProduct(name, price, customsfee));
            }
        }

        System.out.println();
        System.out.println("PRICES TAG:");

        for(Product pt: lista){
            System.out.println(pt.getName() + " " + pt.priceTag());
        }

        sc.close();
    }
}
