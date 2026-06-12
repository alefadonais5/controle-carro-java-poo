package carro;

public class Carro {
    private boolean ligado;
    private int velocidade;
    private int marcha;


    public  Carro() {
        this.ligado = false;
        this.velocidade = 0;
        this.marcha = 0;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public int getMarcha() {
        return marcha;
    }

    public void setMarcha(int marcha) {
        this.marcha = marcha;
    }

    public void ligar(){
        this.ligado = true;
    }

    public void desligar(){
        if (this.marcha == 0 && velocidade == 0){
            this.ligado = false;
        }
    }

    public boolean acelerar(){
        if (this.ligado && this.velocidade < 120){
            if (this.marcha > 0 && velocidade < velocidadeMaximaDaMarcha()){
                velocidade++;
                return true;
            }
        }
        return false;
    }

    public void desacelerar(){
        if (this.ligado && velocidade > 0){
            velocidade--;
        }
    }

    public void subirMarcha(){
        if (this.ligado && this.marcha == 0 && velocidade <= 20){
            this.marcha = 1;
        }else if (this.marcha == 1 && velocidade >= 21){
            this.marcha = 2;
        }else if (this.marcha == 2 && velocidade >= 41){
            this.marcha = 3;
        }else if (this.marcha == 3 && velocidade >= 61){
            this.marcha = 4;
        }else if (this.marcha == 4 && velocidade >= 81){
            this.marcha = 5;
        }else if (this.marcha == 5 && velocidade >= 101){
            this.marcha = 6;
        }
    }

    public void reduzirMarcha(){
        if (this.ligado && this.marcha == 6 && velocidade <= 100){
            this.marcha = 5;
        }else if (this.marcha == 5 && velocidade <= 80){
            this.marcha = 4;
        }else if (this.marcha == 4 && velocidade <= 60){
            this.marcha = 3;
        }else if (this.marcha == 3 && velocidade <= 40){
            this.marcha = 2;
        }else if (this.marcha == 2 && velocidade <= 20){
            this.marcha = 1;
        }else  if (this.marcha == 1 && velocidade == 0){
            this.marcha = 0;
        }
    }

    public String virarEsquerdaDireita(){
        if (this.ligado && velocidade >=1 && velocidade <=40){
            return "Carro virou a esquerda/direita";
        }else {
            return "Não virar a esquerda/direita.";
        }
    }
    public int velocidadeMaximaDaMarcha(){
        if (this.marcha == 1){
            return 20;
        }else if (this.marcha == 2){
            return  40;
        }else if (this.marcha == 3){
            return 60;
        }else if (this.marcha == 4){
            return 80;
        }else if (this.marcha == 5){
            return 100;
        }else if (this.marcha == 6){
            return 120;
        }
        return 0;
    }
}
