import java.util.Random;
import java.util.Scanner;
public class Cine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int precio=0;

        Clasica clasica = new Clasica(8, "Kun fu Panda");
        TresD tresd = new TresD(8, "Como entrenar a tu dragon", 5);

        int[][] asientos = new int[5][10];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                asientos[i][j] = rand.nextInt(11);
            }
        }
        System.out.println("Introduzca el tipo de proyeccion:");
        String tipo = sc.nextLine().toLowerCase();
        if (tipo.equals("clasica")) {
            precio=clasica.calcularPrecio();
        }if (tipo.equals("3d")) {
            precio=tresd.calcularPrecio();
        }if (precio==0){
            throw new ProyeccionIncorrectaExcepcion("Tipo de proyeccion incorrecta, debe ser: Clasica/3D");
        }
        System.out.println("Introduzca el horario en el que le gustaria ir:");
        String horario = "nada";
        horario = sc.nextLine().toLowerCase();

        if (horario.equals("mañana")){
            System.out.println("Dispinibilidad de la sala: ");
            mostrarMañana(asientos);
        }if (horario.equals("tarde")){
            System.out.println("Dispinibilidad de la sala: ");
            mostrarTarde(asientos);
        }if (horario.equals("nada")){
            throw new HorarioIncorrectoExcepcion("No es un horario valido, debe ser: Mañana/Tarde");
        }

        System.out.println("Introduzca el numero de asiento para reservar: ");
        int asiento = sc.nextInt();
        int i=0;
        int resta=10;
        switch(asiento) {
            case 1, 2, 3, 4, 5, 6, 7, 8, 9, 10:
                i = 0;
                break;
            case 11, 12, 13, 14, 15, 16, 17, 18, 19, 20:
                i = 1;
                break;
            case 21, 22, 23, 24, 25, 26, 27, 28, 29, 30:
                i = 2;
                break;
            case 31, 32, 33, 34, 35, 36, 37, 38, 39, 40:
                i = 3;
                break;
            case 41, 42, 43, 44, 45, 46, 47, 48, 49, 50:
                i = 4;
                break;
        }
        if ((asientos[i][asiento - (i * resta) - 1]) > 5) {
            throw new AsientoNoDisponibleExcepcion("El asiento ya esta reservado");
        } else {
            System.out.println("Asiento comprado");
            System.out.println("Precio: " + precio + "€");
        }
    }

    public static void mostrarMañana(int [][] asientos) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                if (asientos[i][j] > 5) {
                    System.out.print("X ");
                }else  {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }

    public static void mostrarTarde(int [][] asientos) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                if (asientos[i][j] > 5) {
                    System.out.print("X ");
                }else  {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }
}