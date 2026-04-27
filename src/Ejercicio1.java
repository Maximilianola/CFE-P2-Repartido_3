void main(String[] args) {
    int array []={10,4,5,7,3,5,7,9,4,2,5,7,-56};
    int pares=0;
    int impares=0;

    System.out.println("Según el arreglo: ");

    for (int i=0;i<array.length-1;i++){

        if (i==array[array.length-1]) {
            System.out.print(array[array.length - 1]);
        } else{
            System.out.print(array[i] + ", ");
        }

        if (array[i]%2==0){
            pares++;
        }else{
            impares++;
        }
    }
    System.out.println();
    System.out.println();
    System.out.println("Hay " + pares + " PARES, y " + impares + " IMPARES");
}