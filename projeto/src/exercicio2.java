
    static void main() {
    Scanner sc = new Scanner(System.in);
        double valor;
        IO.println("valor");
        valor = sc.nextDouble();
        if (valor >100 && valor<=500){
            IO.println("desconto 10%");
            IO.println(valor*0.1);
        } else if (valor>500) {
            IO.println("desconto de 20%");
            IO.println(valor*0.2);
        }else if (valor<=0){
            IO.println("invalido");
        }else{
            IO.println("sem desconto");



        }}




