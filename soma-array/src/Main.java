void main() {
    int[] lista = {1, 2, 3, 4, 5};
    new somaArray(lista);
}

class somaArray {
    public somaArray(int[] lista) {
        int soma = 0;
        for (int i = 0; i < lista.length; i++) {
            soma += lista[i];
        }
        System.out.println(soma);
    }
}