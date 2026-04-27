void main() {

    int matriz[][] = new int[3][3];

    int fila1 = 0;
    int fila2 = 0;
    int fila3 = 0;

    for (int i = 0; i < matriz.length; i++) {

        System.out.print("[ ");

        for (int j = 0; j < matriz[i].length; j++) {

            matriz[i][j] = (int)(Math.random() * 10);

            if (j == matriz[i].length - 1) {
                System.out.print(matriz[i][j]);
            } else {
                System.out.print(matriz[i][j] + ", ");
            }
        }

        System.out.println(" ]");
    }

    for (int i = 0; i < matriz.length; i++) {

        for (int j = 0; j < matriz[i].length; j++) {

            if (i == 0) fila1 += matriz[i][j];
            if (i == 1) fila2 += matriz[i][j];
            if (i == 2) fila3 += matriz[i][j];
        }
    }

    System.out.println("Suma fila 1: " + fila1);
    System.out.println("Suma fila 2: " + fila2);
    System.out.println("Suma fila 3: " + fila3);
}