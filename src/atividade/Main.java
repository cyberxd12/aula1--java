
package atividade;

public class Main {

    public static void main(String[] args) {
        Bola b = new Bola();
        Quadrado q = new Quadrado();
        Retangulo r = new Retangulo();
        ControleTv ct = new ControleTv();
        
        b.setCor("vermelho");
        q.setLado(2);
        r.setBase(2);
        r.setAltura(4);
        ct.setCanal(10);
        
        System.out.println("a cor da bola e "+ b.getCor()+"\n");
        System.out.println("a area do quadrado e "+ q.calcularArea() + "\n");
        System.out.println("a area do retangulo e "+ r.calcularArea()+"\n");
        System.out.println("o perimetro do retangulo e "+ r.calcularPerimetro()+"\n");
        ct.aumentarVolume();
        ct.aumentarVolume();
        ct.reduzirVolume();
        System.out.println("o volume da tv esta em "+ ct.getVolume());
    }
    
}
