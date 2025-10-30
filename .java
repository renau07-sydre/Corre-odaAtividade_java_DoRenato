import java.util.Scanner;

public class PrecoCombustivel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ==== PREÇOS ====
        double precoAlcool = 1.90;
        double precoGasolina = 2.50;

        // ==== ENTRADAS ====
        System.out.println("=== POSTO DE GASOLINA ===");
        System.out.print("Digite o tipo de combustível (A - Álcool, G - Gasolina): ");
        String tipo = input.nextLine().trim().toUpperCase();

        System.out.print("Digite a quantidade de litros: ");
        double litros = input.nextDouble();

        // ==== PROCESSAMENTO ====
        String nomeCombustivel;
        double precoUnitario, desconto;

        if (tipo.equals("A")) {
            nomeCombustivel = "Álcool";
            precoUnitario = precoAlcool;
            desconto = (litros <= 20) ? 0.03 : 0.05;
        } else if (tipo.equals("G")) {
            nomeCombustivel = "Gasolina";
            precoUnitario = precoGasolina;
            desconto = (litros <= 20) ? 0.04 : 0.06;
        } else {
            System.out.println("Tipo de combustível inválido! Use 'A' para Álcool ou 'G' para Gasolina.");
            input.close();
            return;
        }

        double valorSemDesconto = litros * precoUnitario;
        double valorComDesconto = valorSemDesconto * (1 - desconto);

        // ==== SAÍDA ====
        System.out.println("\n=== NOTA DO ABASTECIMENTO ===");
        System.out.println("Tipo de combustível: " + nomeCombustivel);
        System.out.println("Quantidade de litros: " + litros);
        System.out.printf("Valor sem desconto: R$ %.2f%n", valorSemDesconto);
        System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
        System.out.printf("Valor total a pagar: R$ %.2f%n", valorComDesconto);

        input.close();
    }
}