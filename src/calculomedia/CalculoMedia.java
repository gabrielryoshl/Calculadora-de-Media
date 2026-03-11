package calculomedia;
import java.util.Scanner;

public class CalculoMedia {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        String nome;
        double n1, n2, n3, media;
        
        System.out.print("Informe seu nome: ");
        nome = sc.nextLine();
        
        System.out.print("Digite sua nota na primeira prova: ");
        n1 = sc.nextDouble();
        
        System.out.print("Digite sua nota na segunda prova: ");
        n2 = sc.nextDouble();
        
        System.out.print("Digite sua nota na terceira prova: ");
        n3 = sc.nextDouble();
        
        media = (n1+n2+n3)/3;
        
        System.out.printf("Olá %s a média de suas notas é de: %.2f",nome,media);
        
        sc.close();
    }
}