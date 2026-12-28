package Modulo9_Heranca_Polimorfismo.Entities;

import Modulo3.DOwhile;

public class PFisica extends Contribuente{

    private static final double TAXAABAIXOMEDIA = 15 / 100.0;
    private static final double TAXAACIMAMEDIA = 25 / 100.0;
    private static final double TAXAGASTOSSAUDE = 50 / 100.0;



    private double gastosSaude;

    public PFisica(){super();}

    public PFisica(String nome, double ganhoAnual, double gastosSaude) {
        super(nome, ganhoAnual);
        this.gastosSaude = gastosSaude;
    }

    public double getGastosSaude() {
        return gastosSaude;
    }


    @Override
    public double taxa() {
        double impostoRenda = 0;
        double impostoSaude = 0;

        if (ganhoAnual <= 20000.00){
                impostoRenda = ganhoAnual * TAXAABAIXOMEDIA;
        }
        else{
                impostoRenda = ganhoAnual * TAXAACIMAMEDIA;
        }

        if ( gastosSaude > 0){

            impostoSaude = gastosSaude * TAXAGASTOSSAUDE;
        }

        return impostoRenda - impostoSaude;

    }
}
