
package atividade;


public class ControleTv {
    private int canal;
    private int volume = 10;
    
    public ControleTv(){};

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        this.canal = canal;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
    
    public void aumentarVolume(){
        volume++;
        System.out.println("volume aumentado em 1\n");
    }
    
    public void reduzirVolume(){
        volume--;
        System.out.println("volume reduzido em 1\n");
    }
}
