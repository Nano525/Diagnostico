import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int suma = 0;
        System.out.println("Digite el numero 0 para terminar");
        do{
            System.out.println("Digite um numero: ");
            numero = sc.nextInt();
            if(numero!= 0){
                System.out.println("Pusiste este numero" + numero);
                suma += numero;
            }
        }while(numero != 0);
        System.out.println("La suma total de los numeros es: " + suma);


    }
}
