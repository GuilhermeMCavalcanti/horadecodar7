import java.util.ArrayList;

public class CadastroHospedes {

    static ArrayList<String> hospedes = new ArrayList<>();


    public static void menu_hospedes() {
        System.out.println("\n=== Cadastro de Hóspedes ===");
        System.out.println("1.) Cadastrar");
        System.out.println("2.) Pesquisar por nome exato");
        System.out.println("3.) Pesquisar por prefixo");
        System.out.println("4.) Listar");
        System.out.println("5.) Atualizar");
        System.out.println("6.) Remover");
        System.out.println("7.) Voltar");

        int escolha = Hotel.input.nextInt();
        Hotel.input.nextLine();

        if (escolha == 1) {
            cadastrar();
        }else if (escolha == 2) {
            pesquisar_exato();
        }else if (escolha == 3) {
            pesquisar_prefixo();
        }else if (escolha == 4) {
            listar();
        }else if (escolha == 5) {
            atualizar();
        }else if (escolha == 6) {
            remover();
        }else if (escolha == 7) {
            Hotel.menu();
        }else {
            System.out.println("Por favor, informe uma opção válida");
            menu_hospedes();
        }
    }

    public static void cadastrar(){
        if (hospedes.size() >= 15){
            System.out.println("Máximo de cadastros atingido");
            menu_hospedes();
            return;
        }

        System.out.print("Nome do hóspede: ");
        String nome = Hotel.input.nextLine();

        if (hospedes.contains(nome)){
            System.out.println("Hóspede já cadastrado");
            menu_hospedes();
            return;
        }

        hospedes.add(nome);
        System.out.println("Hóspede cadastrado com sucesso.");
        menu_hospedes();
    }

    public static void pesquisar_exato() {
        System.out.print("Nome: ");
        String nome = Hotel.input.nextLine();

        if (hospedes.contains(nome)){
            System.out.println("Hóspede "+ nome +" foi encontrado");
        } else {
            System.out.println("Hóspede não encontrado");
        }

        menu_hospedes();
    }

    public static void pesquisar_prefixo(){
        System.out.print("Prefixo: ");
        String prefixo = Hotel.input.nextLine();
        boolean achou = false;

        System.out.println("Resultados:");
        for (int i = 0; i < hospedes.size(); i++){
            if (hospedes.get(i).startsWith(prefixo)) {
                System.out.println("[" + (i + 1) + "] " + hospedes.get(i));
                achou = true;
            }
        }

        if (!achou) System.out.println("Hóspede não encontrado");
        menu_hospedes();
    }

    public static void listar() {
        if (hospedes.size() == 0){
            System.out.println("Nenhum hóspede cadastrado.");
            menu_hospedes();
            return;
        }

        for (int i = 0; i < hospedes.size(); i++){
            System.out.println("[" + (i + 1) + "] " + hospedes.get(i));
        }

        menu_hospedes();
        }

    public static void atualizar() {
        if (hospedes.size() == 0){
            System.out.println("Nenhum hóspede cadastrado.");
            menu_hospedes();
            return;
        }

        listar_simples();

        System.out.print("Índice para atualizar: ");
        int idx = Hotel.input.nextInt() - 1;
        Hotel.input.nextLine();

        if (idx < 0 || idx >= hospedes.size()){
            System.out.println("Índice inválido.");
            menu_hospedes();
            return;
        }

        System.out.print("Novo nome: ");
        String novo = Hotel.input.nextLine();
        hospedes.set(idx, novo);
        System.out.println("Operação realizada com sucesso");
        menu_hospedes();
    }

    public static void remover(){
        if (hospedes.size() == 0){
            System.out.println("Nenhum hóspede cadastrado.");
            menu_hospedes();
            return;
        }

        listar_simples();

        System.out.print("Índice para remover: ");
        int idx = Hotel.input.nextInt() - 1;
        Hotel.input.nextLine();

        if (idx < 0 || idx >= hospedes.size()){
            System.out.println("Índice inválido.");
            menu_hospedes();
            return;
        }

        hospedes.remove(idx);
        System.out.println("Operação realizada com sucesso");
        menu_hospedes();
    }

    public static void listar_simples() {
        for (int i = 0; i < hospedes.size(); i++){
            System.out.println("[" + (i + 1) + "] " + hospedes.get(i));
        }
    }
}