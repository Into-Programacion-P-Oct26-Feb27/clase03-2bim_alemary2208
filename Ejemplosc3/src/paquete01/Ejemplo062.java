/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo062 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creación de arreglo bidimensionales
        
        int[][] arreglo1 = {{10, 41, 40}, {1, 2, 3}};
        /*
        10      41      40
        1       2       3
        */
        int suma = 0;
        int valor;
        int sumaIndices = 0;
        for (int fila = 0; fila < arreglo1.length; fila++) {
            for (int col = 0; col < arreglo1[fila].length; col++) {
                valor = arreglo1[fila][col];
                sumaIndices = fila + col;
                
                if (sumaIndices %2 == 0 && sumaIndices >0){
                    /*
                    la condicion nos esta diciendo que la variable "sumaIndices"
                    dividido para 2 debe ser igual a 0 porque asi se sabe si el valor delindice es par 
                    o impar y ademas la condicion tambien nos dice que el valor
                    del inide debe ser diferente a 0
                    */
                    suma = suma + valor;
                }
                
            }
        }
        System.out.printf("Suma de valores del arreglo: %d\n", suma);
    }
    
}
