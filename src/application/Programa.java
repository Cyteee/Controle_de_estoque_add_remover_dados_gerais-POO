package application;

import entities.Produto;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Produto produto = new Produto();

        System.out.println("Digite os dados do produto: ");

        System.out.print("Nome: ");
        produto.nome = sc.nextLine();

        System.out.print("Preco: ");
        produto.preco = sc.nextDouble();

        System.out.print("Quantidade: ");
        produto.quantidade = sc.nextInt();

        System.out.println();
        System.out.println("Informacoes do produto: " + produto);

        System.out.println();
        System.out.print("Digite o numero de produtos para serem adicionados no estoque: ");
        int quantidade = sc.nextInt();
        produto.addProdutos(quantidade);
        System.out.println();
        System.out.print("Dados atualizados: " + produto);
        System.out.println();
        System.out.print("Digite o numero de produtos para serem adicionados no estoque: ");
        quantidade = sc.nextInt();
        produto.removerProdutos(quantidade);

        sc.close();
    }
}