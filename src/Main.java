import java.util.Scanner;

public class Main {

    public static void menu(){

        System.out.println("|---0---Salir--------------------------|");
        System.out.println("|---1---Fahrenheit---------------------|");
        System.out.println("|---2---Celsius------------------------|");
        System.out.println("|---3---Kelvin-------------------------|");

    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Fahrenheit f = new Fahrenheit();
        Fahrenheit fa;
        Celsius c = new Celsius();
        Celsius ce;
        Kelvin k = new Kelvin();
        Kelvin ke;
        boolean repetir = true;
        int opc;
        //Fahrenheit fahrenheit = new Fahrenheit(212);
        do {
            try {
                System.out.println("|Que tipo de temperatura vas a ingresar|");
                menu();
                opc = sc.nextInt();
                sc.nextLine();


                System.out.println("Ingresa la temperatura actual");
                float t = sc.nextFloat();
                sc.nextLine();

                switch (opc){
                    case 1:
                        fa = new Fahrenheit(t);
                        System.out.println("Elije la conversion que deseas realizar de los "+fa);

                        System.out.println("1---Celsius----------------------------");
                        System.out.println("2---Kelvin-----------------------------");

                        opc = sc.nextInt();
                        sc.nextLine();

                        switch (opc){
                            case 1:
                                System.out.println(fa+ " son "+c.Parse(fa));
                                break;
                            case 2:
                                System.out.println(fa+ " son "+k.Parse(fa));
                                break;
                        }
                        break;
                    case 2:
                        ce = new Celsius(t);
                        System.out.println("Elije la conversion que deseas realizar de los "+ce);

                        System.out.println("1---Fahrenheit-------------------------");
                        System.out.println("2---Kelvin-----------------------------");

                        opc = sc.nextInt();
                        sc.nextLine();

                        switch (opc){
                            case 1:
                                System.out.println(ce+ " son "+f.Parse(ce));
                                break;
                            case 2:
                                System.out.println(ce+ " son "+k.Parse(ce));
                                break;
                        }
                        break;
                    case 3:
                        ke = new Kelvin();
                        System.out.println("Elije la conversion que deseas realizar de los "+ke);

                        System.out.println("1---Celsius----------------------------");
                        System.out.println("2---Fahrenheit-------------------------");

                        opc = sc.nextInt();
                        sc.nextLine();

                        switch (opc){
                            case 1:
                                System.out.println(ke+ " son "+c.Parse(ke));
                                break;
                            case 2:
                                System.out.println(ke+ " son "+f.Parse(ke));
                                break;
                        }
                        break;
                    case 0:
                        System.out.println("Adios");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Dato no valido");
                sc.nextLine();
            }
        }while (repetir);

    }
}