/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dln_projetjava;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author ilian
 */
public class DLN_ProjetJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random tirage = new Random();
        
        int nbrtire = tirage.nextInt(100)+1;    //tirage d'un nombre entre 1 et 100
        
        System.out.println("J'ai choisi un nombre entre 1 et 100, essaye de deviner.");
        System.out.println("Entre un nombre :");
        int nbrut = sc.nextInt();   //demande a l'utilisateur de saisir un nombre
        
        if(nbrut == nbrtire){   //si ce nombre et le meme que celui tiré au hasard : gagné
            System.out.println("Tu as trouvé le bon nombre. Bien joue!");
        }
        else{
            System.out.println("Mauvais nombre. Bien essaye!");
            System.out.println("Le nombre etait : "+ nbrtire);
        }
        
    }
    
}
