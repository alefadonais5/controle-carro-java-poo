package carro;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Escolha uma opção: ");
        Scanner input = new Scanner(System.in);
        Carro carro = new Carro();

        int opcao;
        do {
            System.out.println("1 - Ligar carro\n 2 - Desligar carro\n 3 - Acelerar\n 4 - Desacelerar\n 5 - Subir marcha\n 6 - Reduzir marcha\n 7 - Ver velocidade\n 8 - Ver marcha\n 9 - Virar\n 10 - Sair");
            opcao = input.nextInt();
            switch (opcao) {
                case 1:
                    carro.ligar();
                    System.out.println("Carro Ligado!");
                    break;
                case 2:
                    carro.desligar();
                    System.out.println("Carro Desligado!");
                    break;
                case 3:
                    if (carro.acelerar()) {
                        System.out.println("Carro Acelerado!");
                    }else {
                        System.out.println("Não foi possível acelerar.");
                    }
                    break;
                case 4:
                    carro.desacelerar();
                    System.out.println("Carro Desacelerado!");
                    break;
                case 5:
                    carro.subirMarcha();
                    System.out.println("Carro Subiu de Marcha!");
                    break;
                case 6:
                    carro.reduzirMarcha();
                    System.out.println("Carro ReduzirMarcha!");
                    break;
                case 7:
                    System.out.println("Velocidade do Carro " + carro.getVelocidade() + "Km");
                    break;
                case 8:
                    System.out.println(carro.getMarcha() + " Marcha");
                    break;
                case 9:
                    System.out.println(carro.virarEsquerdaDireita());
                    break;
                case 10:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção Invalida");
            }

        }while (opcao != 10);

    }

}

