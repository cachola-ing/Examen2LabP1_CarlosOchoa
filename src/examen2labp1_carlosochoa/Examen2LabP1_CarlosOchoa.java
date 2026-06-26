/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen2labp1_carlosochoa;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Carlos Antonio
 */
public class Examen2LabP1_CarlosOchoa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int opcion;
        
        do{
            System.out.println("====MENU====");
            System.out.println("1.Ahorcado con arreglos");
            System.out.println("2.Suma de ZN: version malvada");
            System.out.println("4.Salir");
            System.out.println("Ingrese una opcion: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch(opcion){
                case 1:
                    ahorcadoArreglos(scanner,random);
                    break;
                case 2:
                    break;
                case 4:
                    System.out.println("Arrivederci!!!");
                    break;
                
            }
        }while(opcion != 4);
    }//fin del main
    //metodos
    public static void ahorcadoArreglos(Scanner scanner, Random random){
        String [] palabraFacil = {"hangman","scanner","validar","ceviche","strings","3arrays","algebra","program","calculo","chatgpt","pokemon","strokes","11yonce","adriana","bonjovi","gongoli"};
        String [] palabraDificil = {"abc123bac321","crabominable","siguatepeque","cadenascon12","hollowknight","thebattlecat","ventiladores","programacion","eloteconatol","alvaritodiaz","reinapepiada"};
        
        int dificultad;
        
        do{
            System.out.println("Ingrese la dificultad (1.facil/2.dificl): ");
            dificultad = scanner.nextInt();
            scanner.nextLine();
            
            if(dificultad < 1 || dificultad > 2){
                System.out.println("Dificultad no valida >:( ");
                
            }
        }while(dificultad < 1 || dificultad > 2);
        
        String palabra;
        
        if(dificultad == 1){
            palabra = palabraFacil[random.nextInt(palabraFacil.length)];
        }else{
            palabra = palabraDificil[random.nextInt(palabraDificil.length)];
        }
        int vidas;
        
        if(dificultad == 1){
            vidas = 10;
        }else{
            vidas = 8;
        }
        char [] progreso = new char[palabra.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
            
        }
        while(vidas > 0 && !new String(progreso).equals(palabra)){
            
            System.out.println("Vidas: " + vidas);
            System.out.println("Progreso: " + new String(progreso));
            System.out.println("Ingrese un caracter: ");
            char letra = scanner.nextLine().charAt(0);
            
            boolean encontrado = false;
            
            for (int i = 0; i < palabra.length(); i++) {
                if(palabra.charAt(i) == letra){
                    progreso[i] = letra;
                    encontrado = true;
                }  
        }
         if(encontrado){
             System.out.println(letra + " es parte de la cadena");
         }else{
             vidas--;
             System.out.println(letra + " no es parte de la cadena");
         }
         System.out.println();
        }
        if(new String(progreso).equals(palabra)){
            System.out.println("Felicidades, ganaste esta ronda en modo " + ""+ dificultad+ "" + " La palabra era: " + palabra );
        }else{
            System.out.println("perdiste, la palabra era: " + palabra);
        }
    }//fin del metodo
    
}//fin de la clase
