package notasusuario;
import java.util.Scanner;

public class NotasUsuario {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double nota1, nota2, nota3;
        double media;
        
        System.out.println("==== SISTEMA DE NOTAS ====");
        System.out.println("Digite três notas e calcularemos a média!");
        System.out.print("Nota da disciplina 1: ");
        nota1 = sc.nextDouble();
        System.out.print("Nota da disciplina 2: ");
        nota2 = sc.nextDouble();
        System.out.print("Nota da disciplina 3: ");
        nota3 = sc.nextDouble();
        
        System.out.println("Calculando...");
        media = (nota1 + nota2 + nota3) / 3;
        System.out.print("Sua média é: ");
        System.out.printf("%.2f",media);
        System.out.println("\n");
    }
    
}
