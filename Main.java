public class Main {
    public static void main(String[] args) {

System.out.println("Testes do forninho: ");
Forno forno = new Forno(45, 220, 1700, 66, 40, 54);
System.out.println("Volume: " + forno.volume);
System.out.println("Tensão: " + forno.tensao);
System.out.println("Potência: " + forno.potencia);
System.out.println("Largura: " + forno.largura);
System.out.println("Altura: " + forno.altura);
System.out.println("Profundidade: " + forno.profundidade);
System.out.println();
// todos esses atributos devem ser constantes, as atribuções a seguir não podem compilar,
// verifique se estão protegidas e então comente estas linhas:
//forno.volume = 450;
//forno.tensao = 2200;
//forno.potencia = 17000;
//forno.altura = 400;
//forno.largura = 660;
//forno.profundidade = 540;

// Novo Forno
System.out.println("Testes do novo forninho: ");
Forno forno1 = new Forno(84, 220, 1860, 61, 58, 58);
System.out.println("Volume: " + forno1.volume);
System.out.println("Tensão: " + forno1.tensao);
System.out.println("Potência: " + forno1.potencia);
System.out.println("Largura: " + forno1.largura);
System.out.println("Altura: " + forno1.altura);
System.out.println("Profundidade: " + forno1.profundidade);

// métodos para consulta
System.out.println("Consultas de temperatura, ligado ou desligado (teste): ");
System.out.println(forno.temperatura()); // 0 (de 50 a 300)
System.out.println(forno.ligado()); // false
// os atributos temperatura e ligado devem ser inacessíveis (privados)
// não deve compilar, verifique e depois comente as seguintes linhas
//System.out.println(forno.temperatura);
//System.out.println(forno.ligado);
System.out.println();

// interagindo com o forno (submetendo comandos ao objeto)
System.out.println("Testes de aumento da temperatura: ");
System.out.println("Ligado (dá desligado): " + forno.ligado());
forno.aumentarTemperatura(); // liga e vai para 50
System.out.println("Ligado (agora sim): " + forno.ligado());
System.out.println("Temperatura: " + forno.temperatura()); // 50
forno.aumentarTemperatura();
System.out.println("Temperatura: " + forno.temperatura()); // 100
forno.aumentarTemperatura();
System.out.println("Temperatura: " + forno.temperatura()); // 150
forno.aumentarTemperatura();
System.out.println("Temperatura: " +forno.temperatura()); // 200
forno.aumentarTemperatura();
// é isso mesmo, há um step intermediário entre 200 e 250
System.out.println("Temperatura: " + forno.temperatura()); // 220
forno.aumentarTemperatura();
System.out.println("Temperatura: " + forno.temperatura()); // 250
forno.aumentarTemperatura();
System.out.println("Temperatura: " + forno.temperatura()); // 300
System.out.println();
System.out.println("Forçando o aumento de temperatura: ");
forno.aumentarTemperatura(); // já está no máximo
System.out.println("Temperatura: " + forno.temperatura()); // 300
System.out.println("Ligado: " + forno.ligado()); // true
System.out.println();

// reduzindo
System.out.println("Testes de redução da temperatura: ");
forno.diminuirTemperatura();
forno.diminuirTemperatura();
forno.diminuirTemperatura();
System.out.println("Temperatura: " + forno.temperatura()); // 200
System.out.println();

// desligando direto
System.out.println("Desligando diretamente: ");
forno.desligar();
System.out.println("Ligado (desligado, pois houve redução na temperatura até 0 graus): " + forno.ligado()); // false
System.out.println("Temperatura: " + forno.temperatura()); // 0
System.out.println();

// já está desligado
System.out.println("Forno já desligado: ");
forno.diminuirTemperatura();
System.out.println("Ligado (desligado): " + forno.ligado()); // false
System.out.println("Temperatura: " + forno.temperatura()); // 0
System.out.println();

// timer de 1 a 120 minutos
System.out.println("Testes de timer: ");
forno.setTimer(15); // minutos
System.out.println("Timer definido: " + forno.tempoRestante());

forno.aumentarTemperatura();
forno.aumentarTemperatura();
forno.aumentarTemperatura();

System.out.println("Ligado: " +forno.ligado());
System.out.println("Temperatura: " + forno.temperatura());
System.out.println("Tempo Restante: " + forno.tempoRestante());
System.out.println();

System.out.println("Agora testes de ticks do timer: ");
forno.tick(); // tick do timer (baixa 1min)
System.out.println("Tempo: " + forno.tempoRestante());
System.out.println();
System.out.println("Testes de 4 ticks do timer: ");
// +4 ticks
forno.tick(); 
forno.tick(); 
forno.tick(); 
forno.tick();
System.out.println("Tempo após 4 ticks passados: " + forno.tempoRestante());//10
System.out.println("Ligado: " + forno.ligado());//true
System.out.println("Temperatura: " + forno.temperatura());//150
System.out.println();

System.out.println("Testes de 10 ticks do timer: ");
// +10 ticks e o forno é desligado ao fim do timer
forno.tick(); forno.tick(); forno.tick(); forno.tick(); forno.tick();
forno.tick(); forno.tick(); forno.tick(); forno.tick(); forno.tick();
System.out.println("Tempo restante: " + forno.tempoRestante());
System.out.println("Temperatura: " + forno.temperatura());
System.out.println("Ligado: " + forno.ligado()); //false
System.out.println();

// novo timer
System.out.println("Novo timer: ");
forno.setTimer(120);
forno.aumentarTemperatura(); forno.aumentarTemperatura();
System.out.println("Ligado: " + forno.ligado()); //true
System.out.println("Temperatura: " + forno.temperatura()); //100
System.out.println("Tempo Restante: " + forno.tempoRestante()); //120
System.out.println();

System.out.println("Agora, os ticks irão passar até o forninho desligar por completo: ");
while (forno.ligado()) forno.tick(); // tick até desligar

System.out.println("Tempo final: " + forno.tempoRestante());
System.out.println("Ligado: " + forno.ligado());
System.out.println("Temperatura: " + forno.temperatura());
    }
}