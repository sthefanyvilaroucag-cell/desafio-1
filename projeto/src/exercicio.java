import java.util.Scanner;


    static void main() {

        Scanner sc = new Scanner(System.in);
        int numero;
        IO.println("sua idade");
        numero = sc.nextInt();
        if (numero >= 18)
        {
            IO.println("pode votar");
        } else  {
            IO.println("não pode votar");
        }



        }

