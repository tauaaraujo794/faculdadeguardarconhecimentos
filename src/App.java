import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    
        Scanner leitor = new Scanner(System.in);

        System.out.println("peso da primeira carga");
        int cargaA = leitor.nextInt();

        System.out.println("peso da segunda carga");
        int cargaB = leitor.nextInt();

        System.out.println("limite máximo da carga");
        int limiteC = leitor.nextInt();

        int soma = cargaA + cargaB;
 
        if (soma < limiteC) { 
            System.out.println("Operação segura"); 
        } else {
            System.out.println("Alerta de sobrecarga"); 
        }
 }
    }