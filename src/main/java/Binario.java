import java.util.Scanner;
public class Binario {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un número entero");
        System.out.print("= ");
        int n;
        n = sc.nextInt();

        int[] caja = new int[32];
        for(int index = caja.length - 1; index >= 0; index-- ){
            if (n%2 == 0){
                caja[index] = 0;
            } else {
                caja[index] = 1;
            }
            n = n/2;
        }
        System.out.println("El número en binario es: ");
        for(int i = 0; i < caja.length; i++){
            System.out.print(" " + caja[i]);
        }

    }
}
