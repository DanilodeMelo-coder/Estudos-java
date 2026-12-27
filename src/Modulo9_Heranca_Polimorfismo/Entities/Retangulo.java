package Modulo9_Heranca_Polimorfismo.Entities;

import Modulo9_Heranca_Polimorfismo.Entities.Enum.Color;

public class Retangulo extends Shape{

    private double width;
    private double height;

    public Retangulo(){super();}

    public Retangulo(Color color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public double area(){
       return width * height;
    }
}
