import java.util.Scanner;

public class Hotel {

    //Variável global necessária pois é usada em diversas funções
    static String usuario;
    static Scanner input = new Scanner(System.in);

    public static void identidade(){
        System.out.println("Por favor, insira usuário: ");
        usuario = input.nextLine();
        int verificacao = 0;
        int contador = 0;

        while(verificacao == 0){
            System.out.println("Por favor, insira senha: ");
            int senha = input.nextInt();
            input.nextLine();
            contador += 1;

            if (senha == 2678) {
                verificacao = 1;
                System.out.println("Bem-vindo ao Hotel Pônei Saltitante, "+usuario+". É um imenso prazer ter você por aqui!");
            } else if(contador == 3){
                System.out.println("Limite excedido");
                System.exit(0);
            }
        }
    }

    public static void menu(){
        System.out.println("Selecione uma opção \n1.) Reserva de Quartos \n2.) Cadastro de Hóspedes \n3.) Abastecimento de Carros \n4.) Sair");

        int escolha = input.nextInt();
        input.nextLine();

        if (escolha == 1) {
            reserva_quartos();
        } else if (escolha == 2) {
            cadastro_hospedes();
        } else if (escolha == 3) {
            abastecer_carros();
        } else if (escolha == 4) {
            sair();
        } else {
            erro();
        }
    }

    public static void reserva_quartos() {
        System.out.println("HOTEL Pônei Saltitante - RESERVA DE QUARTOS");
        menu();
    }

    public static void cadastro_hospedes() {
        System.out.println("HOTEL Pônei Saltitante - CADASTRO DE HÓSPEDES");
        menu();
    }

    public static void abastecer_carros() {
        System.out.println("HOTEL Pônei Saltitante - ABASTECER");
        menu();
    }

    public static void erro() {
        System.out.println("Por favor, informe um número entre 1 e 4");
        menu();
    }

    public static void sair() {
        System.out.println("Você deseja sair? S/N");

        String escolha = input.nextLine();
        if (escolha.equals("S")) {
            System.out.println("Muito obrigado e até logo, "+usuario);
            System.exit(0);
        } else if (escolha.equals("N")) {
            menu();
        } else {
            System.out.println("Desculpe, mas não compreendi.");
            sair();
        }
    }

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Pônei Saltitante");
        identidade();
        menu();
    }
}