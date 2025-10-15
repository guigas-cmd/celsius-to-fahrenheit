package importScanner;
import java.util.Scanner;
import java.util.Locale;

public class classe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);


        double formulaF = 0;
        String resposta;
        do{
            System.out.println("digite a temperatura em Celsius:  ");
            double celsius = sc.nextDouble();
            sc.nextLine();

            formulaF =  celsius * 1.8 + 32;
            System.out.printf("equivalente em Fahrenheit %.1f \n", formulaF);

            System.out.println("deseja repetir? (s/n)");
            resposta = sc.nextLine();
        } while(resposta.equalsIgnoreCase("s"));



        System.out.println("loop encerrado");
        sc.close();
    }
}