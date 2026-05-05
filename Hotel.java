import java.util.Scanner;
import java.util.ArrayList;

public class Hotel {

    static String usuario;
    static Scanner input = new Scanner(System.in);

    static boolean[] quartos = new boolean[21];
    static ArrayList<String[]> reservas = new ArrayList<>();

    static int eventos_confirmados = 0;
    static double receita_hospedagem = 0;
    static double receita_eventos = 0;


    public static void identidade(){
        System.out.print("Por favor, insira usuário: ");
        usuario = input.nextLine();
        int verificacao = 0;
        int contador = 0;

        while (verificacao == 0){
            System.out.print("Por favor, insira senha: ");
            int senha = input.nextInt();
            input.nextLine();
            contador += 1;

            if (senha == 2678){
                verificacao = 1;
                System.out.println("Bem-vindo ao Hotel Pônei Saltitante, "+usuario+". É um imenso prazer ter você por aqui!");
            }else if (contador == 3){
                System.out.println("Limite excedido");
                System.exit(0);
            }else {
                System.out.println("Senha incorreta.");
            }
        }
    }

    public static void menu() {
        System.out.println("\nSelecione uma opção");
        System.out.println("1.) Reservas de Quartos");
        System.out.println("2.) Cadastro de Hóspedes");
        System.out.println("3.) Eventos");
        System.out.println("4.) Ar-Condicionado");
        System.out.println("5.) Abastecimento");
        System.out.println("6.) Relatórios Operacionais");
        System.out.println("7.) Sair");

        int escolha = input.nextInt();
        input.nextLine();

        if (escolha == 1) {
            reserva_quartos();
        }else if (escolha == 2) {
            CadastroHospedes.menu_hospedes();
        }else if (escolha == 3) {
            eventos();
        }else if (escolha == 4) {
            ar_condicionado();
        }else if (escolha == 5) {
            abastecimento();
        }else if (escolha == 6) {
            relatorios();
        }else if (escolha == 7) {
            sair();
        }else {
            erro();
        }
    }

    public static void mapa_quartos() {
        System.out.println("\nMapa de quartos:");
        for (int i = 1; i <= 20; i++){
            System.out.print("[" + (quartos[i] ? "O" : "L") + "] ");
            if (i % 4 == 0) System.out.println();
        }
        }

    public static void reserva_quartos(){
        System.out.println("\n=== Reservas de Quartos ===");

        System.out.print("Informe o valor da diária: ");
        double diaria = input.nextDouble();
        input.nextLine();

        System.out.print("Informe a quantidade de diárias (1-30): ");
        int dias = input.nextInt();
        input.nextLine();

        if (diaria <= 0 || dias < 1 || dias > 30){
            System.out.println("Valor inválido, " + usuario);
            menu();
            return;
        }

        System.out.print("Informe o nome do hóspede: ");
        String hospede = input.nextLine();

        System.out.print("Tipo de quarto (S/E/L): ");
        String tipo = input.nextLine().toUpperCase();

        double fator;
        String tipo_nome;

        if (tipo.equals("S")){
            fator = 1.00;
            tipo_nome = "Standard";
        }else if (tipo.equals("E")){
            fator = 1.35;
            tipo_nome = "Executivo";
        }else if (tipo.equals("L")) {
            fator = 1.65;
            tipo_nome = "Luxo";
        }else {
            System.out.println("Tipo inválido.");
            menu();
            return;
        }

        int numero_quarto = escolher_quarto();
        if (numero_quarto == -1){
            menu();
            return;
        }

        double subtotal = diaria * dias * fator;
        double taxa = subtotal * 0.10;
        double total = subtotal + taxa;

        System.out.println("\nResumo:");
        System.out.println("Hóspede: " + hospede);
        System.out.println("Quarto: " + numero_quarto + " (" + tipo_nome + ")");
        System.out.printf("Subtotal: R$ %.2f%n", subtotal);
        System.out.printf("Taxa de serviço (10%%): R$ %.2f%n", taxa);
        System.out.printf("Total: R$ %.2f%n", total);

        System.out.print("\n"+usuario+", confirma a reserva? (S/N): ");
        String confirma = input.nextLine().toUpperCase();

        if (confirma.equals("S")){
            quartos[numero_quarto] = true;
            reservas.add(new String[]{hospede, String.valueOf(numero_quarto), String.valueOf(dias), String.valueOf(total)});
            receita_hospedagem += total;
            System.out.println("Reserva efetuada com sucesso.");
        }else {
            System.out.println("Reserva não efetuada.");
        }

        mapa_quartos();
        menu();
    }

    public static int escolher_quarto() {
        while (true){
            System.out.print("Escolha um quarto (1-20): ");
            int numero = input.nextInt();
            input.nextLine();

            if (numero < 1 || numero > 20){
                System.out.println("Número inválido.");
                continue;
            }

            if (quartos[numero]){
                System.out.println("Quarto já está ocupado.");
                System.out.print("Quartos livres: ");
                for (int i = 1; i <= 20; i++) {
                    if (!quartos[i]) System.out.print(i + " ");
                }
                System.out.println();
            }else {
                return numero;
            }
        }
    }


    public static void eventos(){
        System.out.println("\n=== Eventos ===");

        System.out.print("Número de convidados: ");
        int convidados = input.nextInt();
        input.nextLine();

        if (convidados < 0 || convidados > 350){
            System.out.println("Número de convidados inválido");
            menu();
            return;
        }

        String auditorio;

        if (convidados <= 220){
            auditorio = "Laranja";
            if (convidados > 150){
                int cadeiras_extras = convidados - 150;
                System.out.println("Auditório selecionado: Laranja (" + cadeiras_extras + " cadeiras adicionais)");
            }else {
                System.out.println("Auditório selecionado: Laranja");
            }
        }else {
            auditorio = "Colorado";
            System.out.println("Auditório selecionado: Colorado");
        }

        System.out.print("Dia da semana: ");
        String dia = input.nextLine().toLowerCase();

        System.out.print("Hora inicial: ");
        int hora_inicio = input.nextInt();
        input.nextLine();

        System.out.print("Duração (horas): ");
        int duracao = input.nextInt();
        input.nextLine();

        boolean fim_de_semana = dia.equals("sabado") || dia.equals("domingo");
        int hora_limite = fim_de_semana ? 15 : 23;

        if (hora_inicio < 7 || hora_inicio >= hora_limite){
            System.out.println("Horário indisponível.");
            menu();
            return;
        }

        if (duracao < 1 || duracao > 12 || (hora_inicio + duracao) > hora_limite){
            System.out.println("Duração inválida ou evento ultrapassa o horário.");
            menu();
            return;
        }

        System.out.print("Nome da empresa: ");
        String empresa = input.nextLine();

        System.out.println("Auditório reservado para " +empresa+ ": "+dia+" às "+hora_inicio+"hs");

        int garcons_base = (int) Math.ceil((double) convidados / 12);
        int garcons_extra = duracao / 2;
        int total_garcons = garcons_base + garcons_extra;
        double custo_garcons = total_garcons * duracao * 10.50;

        System.out.println("\nGarçons necessários: "+total_garcons);
        System.out.printf("Custo com garçons: R$ %.2f%n", custo_garcons);

        double cafe_litros = convidados * 0.2;
        double agua_litros = convidados * 0.5;
        int salgados = convidados * 7;

        double custo_cafe = cafe_litros * 0.80;
        double custo_agua = agua_litros * 0.40;
        double custo_salgados = (salgados / 100.0) * 34.00;
        double custo_buffet = custo_cafe + custo_agua + custo_salgados;

        System.out.println("\nBuffet:");
        System.out.printf("Café: %.1f L%n", cafe_litros);
        System.out.printf("Água: %.1f L%n", agua_litros);
        System.out.println("Salgados: " + salgados + " un");
        System.out.printf("Custo buffet: R$ %.2f%n", custo_buffet);

        double total_evento = custo_garcons + custo_buffet;

        System.out.println("\nRelatório do evento:");
        System.out.println("Auditório: " + auditorio + " | Empresa: " + empresa);
        System.out.println("Dia: " + dia + " | Início: " + hora_inicio + "hs | Término: " + (hora_inicio + duracao) + "hs");
        System.out.println("Convidados: " + convidados + " | Garçons: " + total_garcons + " | Duração: " + duracao + "h");
        System.out.printf("Custo garçons: R$ %.2f%n", custo_garcons);
        System.out.printf("Custo buffet: R$ %.2f%n", custo_buffet);
        System.out.printf("Total do evento: R$ %.2f%n", total_evento);

        System.out.print("\nConfirmar reserva? (S/N): ");
        String confirma = input.nextLine().toUpperCase();

        if (confirma.equals("S")){
            eventos_confirmados += 1;
            receita_eventos += total_evento;
            System.out.println("Reserva efetuada com sucesso.");
        }else {
            System.out.println("Reserva não efetuada.");
        }

        menu();
    }


    public static void ar_condicionado(){
        System.out.println("\n=== Ar-Condicionado ===");

        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> totais = new ArrayList<>();

        String continuar = "S";

        while (continuar.equals("S")){
            System.out.print("Empresa: ");
            String empresa = input.nextLine();

            System.out.print("Valor por aparelho: ");
            double valor_aparelho = input.nextDouble();

            System.out.print("Quantidade de aparelhos: ");
            int quantidade = input.nextInt();

            System.out.print("Desconto (%): ");
            double desconto_pct = input.nextDouble();

            System.out.print("Mínimo para desconto: ");
            int minimo = input.nextInt();

            System.out.print("Deslocamento: ");
            double deslocamento = input.nextDouble();
            input.nextLine();

            double bruto = valor_aparelho * quantidade;
            double desconto = 0;

            if (quantidade >= minimo){
                desconto = bruto * (desconto_pct / 100);
            }

            double total = bruto - desconto + deslocamento;

            System.out.printf("O serviço de " + empresa + " custará R$ %.2f%n", total);

            nomes.add(empresa);
            totais.add(total);

            System.out.print("\nDeseja informar novos dados, "+usuario+"? (S/N): ");
            continuar = input.nextLine().toUpperCase();
        }

        double menor = totais.get(0);
        double maior = totais.get(0);
        String nome_menor = nomes.get(0);
        String nome_maior = nomes.get(0);

        for (int i = 1; i < totais.size(); i++){
            if (totais.get(i) < menor){
                menor = totais.get(i);
                nome_menor = nomes.get(i);
            }
            if (totais.get(i) > maior){
                maior = totais.get(i);
                nome_maior = nomes.get(i);
            }
        }

        double diferenca_pct = ((maior - menor) / maior) * 100;

        System.out.printf("%nMelhor orçamento: " + nome_menor + " - R$ %.2f%n", menor);
        System.out.printf("Pior orçamento: " + nome_maior + " - R$ %.2f%n", maior);
        System.out.printf("Diferença entre propostas: %.1f%%%n", diferenca_pct);

        menu();
    }


    public static void abastecimento() {
        System.out.println("\n=== Abastecimento ===");

        System.out.print("Wayne Oil -> Álcool: ");
        double wayne_alcool = input.nextDouble();
        System.out.print("Wayne Oil -> Gasolina: ");
        double wayne_gasolina = input.nextDouble();

        System.out.print("Stark Petrol -> Álcool: ");
        double stark_alcool = input.nextDouble();
        System.out.print("Stark Petrol -> Gasolina: ");
        double stark_gasolina = input.nextDouble();
        input.nextLine();

        String wayne_combustivel = melhor_combustivel(wayne_alcool, wayne_gasolina);
        String stark_combustivel = melhor_combustivel(stark_alcool, stark_gasolina);

        double wayne_total = wayne_combustivel.equals("Álcool") ? wayne_alcool * 42 : wayne_gasolina * 42;
        double stark_total = stark_combustivel.equals("Álcool") ? stark_alcool * 42 : stark_gasolina * 42;

        System.out.println();
        System.out.printf("Wayne Oil: melhor opção = " + wayne_combustivel + " | Total (42L) = R$ %.2f%n", wayne_total);
        System.out.printf("Stark Petrol: melhor opção = " + stark_combustivel + " | Total (42L) = R$ %.2f%n", stark_total);
        System.out.println();

        if (wayne_total <= stark_total){
            System.out.println(usuario + ", é mais barato abastecer com " + wayne_combustivel.toLowerCase() + " no posto Wayne Oil.");
        }else {
            System.out.println(usuario + ", é mais barato abastecer com " + stark_combustivel.toLowerCase() + " no posto Stark Petrol.");
        }

        menu();
    }

    public static String melhor_combustivel(double alcool, double gasolina){
        if (alcool <= gasolina * 0.70){
            return "Álcool";
        }else {
            return "Gasolina";
        }
    }


    public static void relatorios() {
        System.out.println("\n=== Relatórios Operacionais ===");

        int quartos_ocupados = 0;
        for (int i = 1; i <= 20; i++){
            if (quartos[i]) quartos_ocupados += 1;
        }

        System.out.println("Reservas confirmadas:    " + reservas.size());
        System.out.printf("Taxa de ocupação:         %.1f%%%n", (quartos_ocupados / 20.0) * 100);
        System.out.println("Hóspedes cadastrados:    " + CadastroHospedes.hospedes.size());
        System.out.println("Eventos confirmados:     " + eventos_confirmados);
        System.out.printf("Receita hospedagem:       R$ %.2f%n", receita_hospedagem);
        System.out.printf("Receita eventos:          R$ %.2f%n", receita_eventos);
        System.out.printf("Receita total:            R$ %.2f%n", receita_hospedagem + receita_eventos);

        menu();
    }

    public static void erro() {
        System.out.println("Por favor, informe uma opção válida");
        menu();
    }

    public static void sair(){
        System.out.print("Você deseja sair? S/N: ");
        String escolha = input.nextLine();
        if (escolha.equals("S")){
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