import java.util.Scanner;

void main(String[] args) {
    Scanner leer=new Scanner(System.in);
    int matriz[][]=new int[4][4];

    System.out.println("Ingrese los valores de la matriz 4x4.");

    for (int i=0;i< matriz.length;i++){
        for (int j=0;j<matriz.length;j++){
            System.out.print("Ingrese valor " + "[" + i + "]" + "[" + j + "]: ");
            matriz[i][j]= leer.nextInt();
        }
    }

    System.out.println();
    System.out.println("La matriz ingresada es: ");

    for (int i = 0; i < matriz.length; i++) {

        System.out.print("[ ");

        for (int j = 0; j < matriz[i].length; j++) {

            if (j == matriz[i].length - 1) {
                System.out.print(matriz[i][j]);
            } else {
                System.out.print(matriz[i][j] + ", ");
            }
        }

        System.out.println(" ]");

    }
    System.out.println();
    System.out.print("Diagonal principal: ");
    for (int i=0;i<matriz.length;i++){
        System.out.print(matriz[i][i] + " ");
    }
}