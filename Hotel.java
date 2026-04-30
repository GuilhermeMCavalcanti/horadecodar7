import java.util.Scanner;

public class Hotel {

  public static void reserva_quartos() {
    System.out.println("HOTEL Pônei Saltitante - RESERVA DE QUARTOS");
    main(null);
  }

  public static void cadastro_hospedes() {
    System.out.println("HOTEL Pônei Saltitante - CADASTRO DE HÓSPEDES");
    main(null);
  }

  public static void abastecer_carros() {
    System.out.println("HOTEL Pônei Saltitante - ABASTECER");
    main(null);
  }

  public static void erro() {
    System.out.println("Por favor, informe um número entre 1 e 4");
    main(null);
  }

  public static void sair() {
    System.out.println("Você deseja sair? S/N");

    Scanner sair = new Scanner(System.in);
    
    String escolha = sair.nextLine();
    if (escolha.equals("S")) {
      System.exit(0);
    } else if (escolha.equals("N")) {
      main(null);
    } else {
      System.out.println("Desculpe, mas não compreendi.");
      sair();
    }
    
  }

  public static void identidade(){
    System.out.println("Por favor, insira usuário: ");
    Scanner user = new Scanner(System.in);
    String usuario = user.nextLine();
    int verificacao = 0;
    int contador = 0;

    while(verificacao == 0){

    System.out.println("Por favor, insira senha: ");
    Scanner password = new Scanner(System.in);
    int senha = password.nextInt();
    contador += 1;
    if (senha == 2678) {
      verificacao = 1;
      System.out.println("Bem-vindo ao Hotel Pônei Saltitante, "+usuario+". É um imenso prazer ter você por aqui!");
    }else if(contador == 4){
      System.out.println("Limite excedido");
      main(null);
    }

    }
  }
  
  public static void main(String[] args) {

    System.out.println("Bem-vindo ao Pônei Saltitante");
    
    System.out.println("Selecione uma opção \n1.) Reserva de Quartos \n2.) Cadastro de Hóspedes \n3.) Abastecimento de Carros \n4.) Sair");

    Scanner in = new Scanner( System.in );

    int escolha  = in.nextInt();
    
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
}