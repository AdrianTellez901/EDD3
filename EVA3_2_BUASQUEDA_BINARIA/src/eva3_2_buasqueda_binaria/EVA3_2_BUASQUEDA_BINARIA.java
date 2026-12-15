/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_2_buasqueda_binaria;

/**
 *
 * @author adria
 */
public class EVA3_2_BUASQUEDA_BINARIA {

   /**
    * @param args the command line arguments
    */
   public static void main(String[] args) {
      int[] arreglo = new int [10];
      llenar(arreglo);
      System.out.println("*********ARREGLO ORIGINAL*********");
      imprimir(arreglo);
      selectionSort(arreglo);
      System.out.println("*********ARREGLO ORDENADO*********");
      System.out.println("Que valor buscas?:");
      imprimir(arreglo);
      Sacnner captu = new Scanner(System.in);
      int valor = captu.nextInt();
      System.out.println("valor");
   }
   
}
