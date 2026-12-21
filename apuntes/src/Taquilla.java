package apuntes.src;

import java.util.Scanner;

public class Taquilla {
    public static void main(String[] args) {

        int[][] sala = {
                { 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0 },
                { 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 1, 1, 1, 0 },
                { 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 }
        };

        char[] letrasFilas = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J' };

        String[] mosaicos = { "[ ]", "[X]", "[/]", "[D]" };
        String MOSAICO_PROPUESTA = "[*]";

        int[] precios = { 6, 6, 6, 9, 9, 9, 9, 9, 7, 7 };

        final int FILA_IDEAL = 6;
        
    
        System.out.println("PANTALLA");

        for (int contadorAsientos=0;contadorAsientos<16;contadorAsientos++){
           
           if (contadorAsientos < 9) {
               System.out.print("  "+(contadorAsientos + 1));
           }else{
                System.out.print(" "+(contadorAsientos + 1));
              }
        }
        System.out.println();

        for (int fila=0; fila < sala.length; fila++){
            System.out.print(letrasFilas[fila]);
            
           
            for (int columna=0;columna<sala[fila].length;columna++){ 

                 if (columna==8){

                System.out.print(" ");
            }

                System.out.print(mosaicos[sala[fila][columna]]);
        
            }
            
         System.out.println();
           
        }




    }
    
}
