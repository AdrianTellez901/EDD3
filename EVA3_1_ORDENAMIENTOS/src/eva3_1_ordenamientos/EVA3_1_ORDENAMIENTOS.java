/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_1_ordenamientos;

/**
 *
 * @author adria
 */
public class EVA3_1_ORDENAMIENTOS {

   /**
    * @param args the command line arguments
    */
   public static void main(String[] args) {
      // TODO code application logic here
      int [] original, selection;
      original = new int[10];
      llenar(original);
      System.out.println("--- ARREGLO ORIGINAL---");
      imprimir(original);
      selection = copiar(original);
      System.out.println("\n--- ARREGLO COPIA ---");
      imprimir(selection);
      
      selectionSort(selection);
      System.out.println("\n--- ORDENADO POR SELECTION SORT ---");
      imprimir(selection);
      int[] insercion = copiar(original);
      
      System.out.println("\n--- ORDENADO POR INSERTION SORT ---");
      insertinSort(insercion);
      imprimir(insercion);
      
   }
   
   
   public static void llenar(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++){
         arreglo[i] = (int)(Math.random() * 100);

      }

   }
   public static void imprimir(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++){
         System.out.print("[" + arreglo[i] + "] ");
      }
      System.out.println("");
   }
   public static int[] copiar(int[] arreglo){
      int[] copia = new int[arreglo.length];
      
      for (int i = 0; i < arreglo.length; i ++){
         copia[i] = arreglo[i];
      }
      return copia; 
   }
   //o(N^2)
        public static void selectionSort(int [] arreglo){
            for(int i =0;i<arreglo.length;i++){//pasadas *runs
                int min = i;
                for(int j=i+1; j<arreglo.length; j++){//busqueda
                    //Busqueda del minimo mas little
                    if(arreglo[min]>arreglo[j]){
                        min=j;//nuevo valor mas pequeño
                    }
                }
                //swap
                int temp =arreglo[min];
                arreglo[min]=arreglo[i];
                arreglo[i]=temp;
                

            }
        }
        
        
        public static void insertinSort(int [] arreglo){
           for (int i = 1; i < arreglo.length; i++) {
              int temp = arreglo[i];
              int insP = i;
              
              while (insP > 0 && arreglo[insP - 1] > temp){
                 arreglo[insP] = arreglo [insP - 1];
              }
              arreglo[insP] = temp;
           
           }
           
        }
}
