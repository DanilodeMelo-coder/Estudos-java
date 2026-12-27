package Modulo9_Heranca_Polimorfismo;

import Modulo9_Heranca_Polimorfismo.Entities.Circulo;
import Modulo9_Heranca_Polimorfismo.Entities.Enum.Color;
import Modulo9_Heranca_Polimorfismo.Entities.Retangulo;
import Modulo9_Heranca_Polimorfismo.Entities.Shape;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class aula_146 {
    public static void main(String[] args){

        List<Shape> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Entre com o numero de formas: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){

            System.out.println("Dados da #" + i + " Forma");

            System.out.print("Retangulo(R) ou Circulo(C)? ");
            char rc = sc.next().charAt(0);

            sc.nextLine();
            System.out.print("Cor (BLACK/BLUE/RED):");
            String color = sc.nextLine();


            if(rc == 'R'){


                System.out.print("Largura: ");
                double width = sc.nextDouble();

                System.out.print("Altura: ");
                double height = sc.nextDouble();

                lista.add(new Retangulo(Color.valueOf(color), width, height));

            }else {

                System.out.print("Raio: ");
                double raio = sc.nextDouble();

                lista.add(new Circulo(Color.valueOf(color), raio));
            }
        }

        System.out.println("AREA DAS FORMAS:");
        for(Shape shape: lista){
            System.out.println(String.format("%.2f",shape.area()));
        }


        sc.close();
    }
}
