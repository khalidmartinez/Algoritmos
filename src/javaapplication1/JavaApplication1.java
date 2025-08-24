/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;

/**
 *
 * @author adona
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          // TODO code application logic here{
        int opcion;
        String pregunta;
        Scanner lector=new Scanner(System.in);
        do{
        System.out.println("########CALCULADORA######");
        System.out.println("1. suma");
        System.out.println("2. resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. Division");
        System.out.println("5. Potencia");
        System.out.println("6. Salir");
        opcion=lector.nextInt();
        switch (opcion) {
            case 1 ->  {
                suma();
                }
            case 2 ->  {
                resta();
                }
             case 3 ->  {
                 Multiplicacion();
                }
            case 4 ->  {
                Division();
                }
            case 5 ->  {
                Potencia(); 
               }
            case 6 ->  {
                System.out.println("ADIOS");
                }
             default ->  {
                 System.out.println("Opcion invalida");
                }
       


         }
        
             System.out.println("¿Desea continuar?");
             pregunta=lector.next();
             

        
    }while(pregunta.equals("si"));
}
    public static void suma(){
        int num1, num2, suma;
        Scanner lector=new Scanner(System.in);
        String pregunta;
        do{
        System.out.println("Ingrese el  numero 1.");
        num1=lector.nextInt();
        System.out.println("Ingrese el  numero 2.");
        num2=lector.nextInt();
        suma=num1+num2;
        System.out.println("La suma es: "+suma);
        pregunta=lector.next().toLowerCase();
    }while(pregunta.equals("SI"));
    }
    private static void resta() {
        int num1, num2, resta;
        Scanner lector=new Scanner(System.in);
 String pregunta;
        do{
        System.out.println("Ingrese el  numero 1.");
        num1=lector.nextInt();
        System.out.println("Ingrese el  numero 2.");
        num2=lector.nextInt();
        resta=num1-num2;
        System.out.println("La resta es: "+resta);
         pregunta=lector.next().toLowerCase();
    }while(pregunta.equals("SI"));
    }
    
    private static void Multiplicacion() {
          int num1, num2, Multiplicacion;
        Scanner lector=new Scanner(System.in);
 String pregunta;
        do{
        System.out.println("Ingrese el  numero 1.");
        num1=lector.nextInt();
        System.out.println("Ingrese el  numero 2.");
        num2=lector.nextInt();
        Multiplicacion=num1*num2;
        System.out.println("La multiplicacion es: "+Multiplicacion);
         pregunta=lector.next().toLowerCase();
    }while(pregunta.equals("SI"));
    }

    private static void Division() {
         int num1, num2, division;
        Scanner lector=new Scanner(System.in);
        String pregunta;
        do{
        System.out.println("Ingrese el  numero 1.");
        num1=lector.nextInt();
        System.out.println("Ingrese el  numero 2.");
        num2=lector.nextInt();
        if(num2==0){
            System.out.println("Error en la division");
        }else{
        division=num1/num2;
        System.out.println("La division es: "+division);
        }
         pregunta=lector.next().toLowerCase();
    }while(pregunta.equals("SI"));
    }
   
    private static void Potencia() {
        int num1, num2;
        double Potencia;
        Scanner lector=new Scanner(System.in);
         String pregunta;
        do{
        System.out.println("Ingrese la base");
        num1=lector.nextInt();
        System.out.println("Ingrese el  exponente");
        num2=lector.nextInt();
        Potencia=Math.pow(num1, num2);
        System.out.println("La potencia es: "+Potencia);
     pregunta=lector.next().toLowerCase();
    }while(pregunta.equals("SI"));
    }
}
    


  
     
