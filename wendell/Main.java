package wendell;

import java.util.Scanner;

import com.uteis.GerenciadorIdades;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        GerenciadorIdades idades = new GerenciadorIdades();

        while (true) {
            System.out.println("1 - Adicionar idades");
            System.out.println("2 - Listar idades");
            System.out.println("3 - Media das idades");
            System.out.println("4 - Maior idade");
            System.out.println("0 - Sair");
            System.out.print("Informe a opcao desejada: ");
            int opcao = sc.nextInt();

            if (opcao == 0) {
                System.out.println("Saindo...");
                break;
            } else if (opcao == 1) {
                System.out.print("Informe a idade: ");
                int idade = sc.nextInt();
                idades.addIdade(idade);
            } else if (opcao == 2) {
                for (int i : idades.getIdades()) {
                    System.out.print(i + " ");
                }
                System.out.println();
            } else if (opcao == 3) {
                System.out.println(idades.getMedia());
            } else if (opcao == 4) {
                System.out.println(idades.getMaior());
            } else {
                System.out.println("ERROR, opcao invalida!");
            }
        }


        sc.close();
    }
}