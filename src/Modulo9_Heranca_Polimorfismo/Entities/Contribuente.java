package Modulo9_Heranca_Polimorfismo.Entities;

public abstract class Contribuente {

    private String nome;
    protected double ganhoAnual;

    public Contribuente(){};

    public Contribuente(String nome, double ganhoAnual) {
        this.nome = nome;
        this.ganhoAnual = ganhoAnual;
    }

    public String getName() {
        return nome;
    }

    public void setName(String nome) {
        this.nome = nome;
    }

    public double getGanhoAnual() {
        return ganhoAnual;
    }


    public abstract double taxa();
}
