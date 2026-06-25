void main() {
    Scanner teclado = new Scanner(System.in);

    Farenheit Finstancia = new Farenheit();
    Kelvin Kinstancia = new Kelvin();
    Celsius Cinstancia = new Celsius();

    boolean continuar = true;
    int opc = 0;
    int opc_f = 0;
    int opc_c = 0;
    int opc_k = 0;

    System.out.println("Bienvenido al convertidor de grados");

    do {
        try{
            System.out.println("////////");
            System.out.println("Escoja el simbolo de los grados que ingresara");
            System.out.println("1) Celsius\n2) Farenheit\n3) Kelvin\n4) Salir");
            opc = teclado.nextInt();
        }
        catch (Exception ex) {
            teclado.nextLine();
            opc = 0;
            System.out.println("No se acepta ese simbolo, Ingrese un numero");
        }
        switch(opc){

            /* CELSIUS */

            case 1:
                Celsius nuevoCelsius = crearCelsius(teclado);
                try{
                    System.out.println("Escoja a cual los convertira");
                    System.out.println("1) Farenheit\n2) Kelvin\n3) Regresar");
                    opc_c = teclado.nextInt();
                }
                catch(Exception ex){
                    teclado.nextLine();
                    opc_c = 0;
                    System.out.println("No se aceptan ese simbolo, Ingrese un numero");
                }

                switch(opc_c){
                    /* CELSIUS A FARENHEIT */
                    case 1:
                        Farenheit CelaFaren = Finstancia.parse(nuevoCelsius);
                        System.out.println(CelaFaren.toString());
                    break;
                    /* CELSIUS A KELVIN */
                    case 2:
                        Kelvin CelaKel = Kinstancia.parse(nuevoCelsius);
                        System.out.println(CelaKel.toString());
                    break;
                    /* REGRESAR AL MENU PRINCIPAL */
                    case 3:
                        System.out.println("Regresando al menu principal");
                    break;
                    default:
                        System.out.println("Ingrese una opcion");
                    break;
                }
            break;

            /* FARENHEIT */

            case 2:
                Farenheit nuevoFarenheit  = crearFarenheit(teclado);
                try{
                    System.out.println("Escoja a cual los convertira");
                    System.out.println("1) Celsius\n2) Kelvin\n3) Regresar");
                    opc_f = teclado.nextInt();
                }
                catch(Exception ex){
                    teclado.nextLine();
                    opc_f = 0;
                    System.out.println("No se aceptan ese simbolo, Ingrese un numero");
                }
                switch(opc_f){
                    /* FARENHEIT A CELSIUS */
                    case 1:
                        Celsius FarenaCel = Cinstancia.parse(nuevoFarenheit);
                        System.out.println(FarenaCel.toString());
                        break;
                    /* FARENHEIT A KELVIN */
                    case 2:
                        Kelvin farenaKel = Kinstancia.parse(nuevoFarenheit);
                        System.out.println(farenaKel.toString());
                        break;
                    /* REGRESAR AL MENU PRINCIPAL */
                    case 3:
                        System.out.println("Regresando al menu principal");
                        break;
                    default:
                        System.out.println("Ingrese una opcion");
                        break;
                }
            break;

            /* KELVIN */

            case 3:
                Kelvin nuevoKelvin  = crearKelvin(teclado);
                try{
                    System.out.println("Escoja a cual los convertira");
                    System.out.println("1) Farenheit\n2) Farenheit\n3) Regresar");
                    opc_f = teclado.nextInt();
                }
                catch(Exception ex){
                    teclado.nextLine();
                    opc_f = 0;
                    System.out.println("No se aceptan ese simbolo, Ingrese un numero");
                }
                switch(opc_f){
                    /* KELVIN A CELSIUS */
                    case 1:
                        Celsius KelaCel = Cinstancia.parse(nuevoKelvin);
                        System.out.println(KelaCel.toString());
                        break;
                    /* KELVIN A FARENHEIT */
                    case 2:
                        Farenheit KelaFaren = Finstancia.parse(nuevoKelvin);
                        System.out.println(KelaFaren.toString());
                        break;
                    /* REGRESAR AL MENU PRINCIPAL */
                    case 3:
                        System.out.println("Regresando al menu principal");
                        break;
                    default:
                        System.out.println("Ingrese una opcion");
                        break;
                }
            break;

            /* SALIR */

            case 4:
                System.out.println("Saliendo... Gracias!");
                continuar = false;
            break;
            default:
                System.out.println("Opcion ingresada incorrectamente");
            break;
        }
    }while (continuar);
}

public Celsius crearCelsius(Scanner teclado) {
    boolean continuar = true;
    int valor = 0;

    do {
        try{
            System.out.println("Ingresa el valor de la temperatura en celsius");
            valor = teclado.nextInt();
            continuar = false;
        }
        catch (Exception ex) {
            teclado.nextLine();
            System.out.println("Ingrese un numero");
            continuar = true;
        }
    }while(continuar);

    Celsius celsius = new Celsius(valor, "°", "C");
    return celsius;
}

public Farenheit crearFarenheit(Scanner teclado) {
    boolean continuar = true;
    int valor = 0;

    do {
        try{
            System.out.println("Ingresa el valor de la temperatura en farenheit");
            valor = teclado.nextInt();
            continuar = false;
        }
        catch (Exception ex) {
            teclado.nextLine();
            System.out.println("Ingrese un numero");
            continuar = true;
        }
    }while(continuar);

    Farenheit farenheit = new Farenheit(valor, "°", "F");
    return farenheit;
}

public Kelvin crearKelvin(Scanner teclado) {
    boolean continuar = true;
    int valor = 0;

    do {
        try{
            System.out.println("Ingresa el valor de la temperatura en kelvin");
            valor = teclado.nextInt();
            continuar = false;
        }
        catch (Exception ex) {
            teclado.nextLine();
            System.out.println("Ingrese un numero");
            continuar = true;
        }
    }while(continuar);

    Kelvin kelvin = new Kelvin(valor, "°", "K");
    return kelvin;
}