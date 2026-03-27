public class Forno {

    //constantes
    public final int volume;
    public final int tensao;
    public final int potencia;
    public final int largura;
    public final int altura;
    public final int profundidade;

    //estados
    private int temperatura;
    private boolean ligado;
    private int tempoRestante;

    public Forno(int volume, int tensao, int potencia, int largura, int altura, int profundidade){
        this.volume = volume;
        this.tensao = tensao;
        this.potencia = potencia;
        this.largura = largura;
        this.altura = altura;
        this.profundidade = profundidade;

        this.temperatura = 0;
        this.ligado = false;
        this.tempoRestante = 0;
    }

    public int temperatura(){
        return temperatura;
    }
    public boolean ligado(){
        return ligado;
    }
    public int tempoRestante(){
        return tempoRestante;
    }

    //aumentar temp
    public void aumentarTemperatura(){
        if(!ligado)//desligado 
        {
            ligado = true;
            temperatura = 50;
            return;
        }
    
    switch(temperatura){
        case 50: temperatura = 100; 
        break;
        case 100: temperatura = 150; 
        break;
        case 150: temperatura = 200;
        break;
        case 200: temperatura = 220;
        break;
        case 220: temperatura = 250;
        case 250: temperatura = 300;
        break;
        case 300: break;
    }
}
    public void diminuirTemperatura(){
        if(!ligado)//desligado
        return;
        switch (temperatura){
            case 300: temperatura = 250;
            break;
            case 250: temperatura = 220;
            break;
            case 220: temperatura = 200;
            break;
            case 200: temperatura = 150;
            break;
            case 150: temperatura = 100;
            break;
            case 100: temperatura = 50;
            break;
            case 50: desligar();
                    break;

        }
    }
    public void desligar(){
        ligado = false;
        temperatura = 0;
    }
    public void setTimer(int minutos){
        if(minutos >= 1 && minutos <= 120){
            this.tempoRestante = minutos;
        }
    }
    public void tick(){
        if(tempoRestante > 0){
            tempoRestante--;
            if(tempoRestante == 0){
                desligar();
            }
        }
    }
}
