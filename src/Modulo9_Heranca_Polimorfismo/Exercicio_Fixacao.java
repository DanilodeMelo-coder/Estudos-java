package Modulo9_Heranca_Polimorfismo;

import Modulo9_Heranca_Polimorfismo.Entities.Contribuente;
import Modulo9_Heranca_Polimorfismo.Entities.PFisica;
import Modulo9_Heranca_Polimorfismo.Entities.PJuridica;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio_Fixacao {
    void main() {
        Scanner sc = new Scanner(System.in);
        List<Contribuente> listaContribuentes = new ArrayList<>();

        double sum = 0;


        System.out.print("Entre com o numero de contribuentes: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("Dados do #" + i + " Contribuente");


            System.out.print("Pessoa fisica(f)/ Pessoa juridica(j): ");
            char FouJ = sc.next().charAt(0);

            sc.nextLine();
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Renda anual: ");
            double rendaAnual = sc.nextDouble();


            if(FouJ == 'f'){

                System.out.println("Gastos com Saude: ");
                double gastosSaude = sc.nextDouble();

                listaContribuentes.add(new PFisica(nome, rendaAnual, gastosSaude));
            }
            else{
                System.out.print("Numero de funcionarios: ");
                int numeroFuncionarios = sc.nextInt();

                listaContribuentes.add(new PJuridica(nome, rendaAnual, numeroFuncionarios));
            }
        }

        System.out.println("");
        System.out.println("TAXAS POR CONTRIBUENTE: ");

        for(Contribuente p: listaContribuentes){

            sum += p.taxa();

            System.out.println(p.getName() + ": $" + String.format("%.2f", p.taxa()));
        }

        System.out.println("");
        System.out.println("TOTAL DE TAXAS: $" + String.format("%.2f", sum));


        sc.close();
    }
}
