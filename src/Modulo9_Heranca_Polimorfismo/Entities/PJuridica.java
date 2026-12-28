package Modulo9_Heranca_Polimorfismo.Entities;

public class PJuridica extends Contribuente{

    private static final double TAXAFUNCIONARIOABAIXO10 = 16 / 100.0;
    private static final double TAXAFUNCIONARIOACIMA10 = 14 / 100.0;

    private int numeroFuncionarios;

    public PJuridica() {
        super();
    }

    public PJuridica(String nome, double ganhoAnual, int numeroFuncionarios) {
        super(nome, ganhoAnual);
        this.numeroFuncionarios = numeroFuncionarios;
    }

    public int getNumeroFuncionarios() {
        return numeroFuncionarios;
    }

    public void setNumeroFuncionarios(int numeroFuncionarios) {
        this.numeroFuncionarios = numeroFuncionarios;
    }

    @Override
    public double taxa() {

        double impostoPJ = 0;

        if (numeroFuncionarios > 10){

            impostoPJ = ganhoAnual * TAXAFUNCIONARIOACIMA10;
        }
        else{

            impostoPJ = ganhoAnual * TAXAFUNCIONARIOABAIXO10;
        }

        return impostoPJ;

    }
}
