import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("qual é a altura?");
        double altura = sc.nextDouble();

        System.out.print("qual é o peso?");
        double peso = sc.nextDouble();

        double imc = peso / (altura * altura);
        System.out.printf("O seu IMC e %.2f%n", imc);

        System.out.print("Digite 1 para masculino ou 2 para feminino: ");
        int sexo = sc.nextInt();
        double alturaCm = altura * 100;

        double pesoIdeal;
        if (sexo == 1){
            pesoIdeal = alturaCm - 100 -((alturaCm - 150) / 4);
        } else {
            pesoIdeal = alturaCm - 100 - ((alturaCm - 150) / 2.5);
        }
        System.out.printf("Seu peso ideal e %.1f kg%n", pesoIdeal);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc < 25) {
            System.out.println("Peso normal");
        } else if (imc < 30) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidade");
        }

        sc.close();
    }
}