package Modulo10_TratamentoDeExceçoes;

import java.util.InputMismatchException;
import java.util.Scanner;

public class aula152_TryCatch {
    void main(){

        metodo1();

        System.out.println("Fim do programa");

    }

    public static void metodo1(){

        System.out.println("Inicio metodo 1-----------");

        metodo2();

        System.out.println("final metodo 1------------");
    }

    public static void metodo2() {

        System.out.println("Metodo start**********");

        Scanner sc = new Scanner(System.in);

        try {
            String[] vect = sc.nextLine().split(" ");
            int position = sc.nextInt();
            System.out.println(vect[position]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Posição invalida");

            e.printStackTrace();
            sc.next();
        }
        catch (InputMismatchException i) {
            System.out.println("Erro de entrada");
        }

        sc.close();

        System.out.println("metodo finish************");
    }

}
