package apuntes.src;

import java.util.Scanner;

public class Taquilla {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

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

        int filaDooom = -1;
        int columnaDooom=-1;

        for (int buscarDoomFila=0; buscarDoomFila<sala.length;buscarDoomFila++){
            for (int buscarDoomColumna=0;buscarDoomColumna<sala[buscarDoomFila].length;buscarDoomColumna++){
                if (sala[buscarDoomFila][buscarDoomColumna]==3){
                    filaDooom=buscarDoomFila;
                    columnaDooom=buscarDoomColumna;
                }
            }
        }

        System.out.println(filaDooom+" "+columnaDooom);

        int entradasVendidas=0;
        int dineroRecaudado=0;

    
        while (true){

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
            System.out.println("¿Cuántas entradas? (0 para cerrar la taquilla) > ");
            int numeroEntradas= sc.nextInt();

            if (numeroEntradas==0){
                break;
            } else if (numeroEntradas<1 || numeroEntradas>8){
                System.out.println("Los grupos tienen que ser de entre 1 y 8 personas");
                continue;
            }


            int mejorFila=-1;
            int mejorColumna=-1;
            int mejorDistancia=Integer.MAX_VALUE;

            for (int columnas=0; columnas<8; columnas ++){
                boolean hayHueco=true;
                for (int paso= 0; paso<numeroEntradas; paso++){
                    if (sala[columnas][paso]==1 || sala[columnas][paso]==2 || sala[columnas][paso]==3){
                        hayHueco=false;
                        break;
                    }
                }
            }








        }




    }
    
}
