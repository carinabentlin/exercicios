package ListaExercicios_Vetores;
public class exerc3{
    public static void main(String[] args) {
        int principal = 0, secundaria = 0;
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int aux = matriz.length;

        System.out.println("Elementos da diagonal principal:");
        // Itera sobre a matriz
        for (int i = 0; i < matriz.length; i++) {
            // Se o índice da linha for igual ao índice da coluna, é um elemento da diagonal principal
            System.out.println(matriz[i][i]); // Acessa o elemento [i][i]
        }

System.out.println("Elementos da diagonal secundaria:");
        // Itera sobre a matriz
        for (int i = 0; i < aux; i++) {
            //aux = matriz.length;
            System.out.println(matriz[i][aux - 1 - i]); // Acessa o elemento [i][i]
        }

// soma elementos diagonal principal
        for (int i = 0; i < matriz.length; i++) {
            // Se o índice da linha for igual ao índice da coluna, é um elemento da diagonal principal
            principal = matriz[i][i] + principal;
        }
System.out.println("Soma dos elementos da diagonal principal: " +principal);

// soma elementos diagonal secundaria
        for (int i = 0; i < aux; i++) {
            //aux = matriz.length;
            secundaria = matriz[i][aux - 1 - i] + secundaria;
        }
System.out.println("Soma dos elementos da diagonal secundaria: " +secundaria);
    }
}