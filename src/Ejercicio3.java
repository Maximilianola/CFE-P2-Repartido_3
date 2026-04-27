import java.util.Scanner;
void main(String[] args) {
    String nombres[]={"Max", "Guille", "Valentina", "Victoria", "Roberto"};

    Scanner leer = new Scanner(System.in);
    boolean encontrado=false;

    System.out.print("Nombres en el arreglo: ");
    for (String nombre : nombres) {
        System.out.print(nombre + ". ");
    }

    System.out.println("\n" + "\n");
    System.out.print("Ingrese un nombre a buscar: ");
    String persona = leer.nextLine();

    for (int i=0;i<nombres.length;i++) {

        if (persona.equals(nombres[i])){
            encontrado=true;
            break;
        }
    }

    if (encontrado){
        System.out.println("El nombre " + persona + " se encuentra en el arreglo.");
    }else {
        System.out.println("El nombre " + persona + " NO se encuentra en el arreglo.");
    }
}