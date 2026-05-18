/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arreglojava;
import java.util.Scanner;

/**
 Declarar arreglos
 Recorrer Arreglos
 Sumar Arreglos
 Restar 
 Multiplicar
 *
 * @author Elia
 */
public class ArregloJava {

    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in);
        int[] arreglo1=new int[5];
        int [] arreglo2=new int[5];
        int [] resta=new int [5];
        int [] suma=new int [5];
        int [] multiplicacion=new int[5];
        
        //Llenar el primer arreglo
        System.out.println("1ER ARREGLO");
        for(int i=0;i<arreglo1.length;i++){
        System.out.println("Ingresa el valor["+i+"]");
        arreglo1[i]=teclado.nextInt();
    }
        
        //Llenar el segundo arreglo
        System.out.println("2DO ARREGLO");
        for(int i=0;i<arreglo2.length;i++){
        System.out.println("Ingresa el valor["+i+"]");
        arreglo2[i]=teclado.nextInt();
    }
        //operaciones con arreglos
        for(int i=0;i<arreglo1.length;i++){
            suma[i]=arreglo1[i]+arreglo2[i];
            resta[i]=arreglo1[i]-arreglo2[i];
            multiplicacion[i]=arreglo1[i]*arreglo2[i];
        }
        
        //recorrido e impresion
        System.out.println("RESULTADOS PIBLES");
        System.out.println("\n Primer Arreglo:");
        mostrarArreglo(arreglo1);
        
        System.out.println("\n Segundo Arreglo:");
        mostrarArreglo(arreglo2);

        System.out.println("\n Suma Arreglo:");
        mostrarArreglo(suma);
        
        System.out.println("\n Resta Arreglo:");
        mostrarArreglo(resta);
        
        System.out.println("\n Multiplicacion Arreglo:");
        mostrarArreglo(multiplicacion);

        teclado.close();
    }
    
    //metodo para recorrer y mostrar arreglo
    public static void mostrarArreglo(int[] arreglo){
        for(int i=0;i<arreglo.length;i++){
        System.out.println(arreglo[i]+"");
    }
        System.out.println();
}
    }
