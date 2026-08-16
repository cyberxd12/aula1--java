
package atividade;

public class Quadrado {

    private int lado;
    
    public Quadrado(){};

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }
    
    public double calcularArea(){
        return lado * 4;
    }
}


