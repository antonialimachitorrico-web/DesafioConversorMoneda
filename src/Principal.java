import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultarMoneda consultar = new ConsultarMoneda();

        int opcion = 0;
        while (opcion != 8){
            System.out.println("*************************************\n" +
            "Bienvenido al conversor de monedas\n\n" +
            "Ingresar la conversion que desea realizar\n\n"+
            "1.Dolar a Pesos Argentinos\n" +
            "2.Pesos Argentino a Dolar\n"+
            "3.Dolar a Real Brasilero\n"+
            "4.Real Brasilero a Dolar\n" +
            "5.Dolar a Pesos Colombiano\n" +
            "6.Pesos Colombiano a Dolar\n" +
            "7.Convertir a otra moneda\n" +
            "8.Salir\n");
        opcion = lectura.nextInt();
        lectura.nextLine();

        switch (opcion){
            case 1:
                ConvertirMoneda.convertir("USD", "ARS", consultar,lectura);
            case 2:
                ConvertirMoneda.convertir("ARS", "USD", consultar,lectura);
            case 3:
                ConvertirMoneda.convertir("USD", "BRL", consultar,lectura);
            case 4:
                ConvertirMoneda.convertir("BRL", "USD", consultar,lectura);
            case 5:
                ConvertirMoneda.convertir("USD", "COP", consultar,lectura);
            case 6:
                ConvertirMoneda.convertir("COP", "USD", consultar,lectura);
            case 7:
                ConvertirMoneda.convertirOtraMoneda(consultar,lectura);
            case 8:
                System.out.println("Salir...");
                break;
            default:
                System.out.println("Opcion no valida");
                break;
            }
        }
    }
}
