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
        String rep = "oui";
        while(rep.equals("oui")){ //tant que le joueur dit qu'il veut rejouer on rejoue
            
            int nbrtire = tirage.nextInt(100)+1;    //tirage d'un nombre entre 1 et 100
            int nbrut = 1000;   //predéfinis un nombre pas dans l'intervalle pour commencé à comparer
            int essais = 0; //ajout d'un compteur d'essais
        
            System.out.println("J'ai choisi un nombre entre 1 et 100, essaye de deviner.");
            while(nbrut != nbrtire){    //repete jusqu'à que l'utilisateur trouve le nombre
            
                System.out.println("Entre un nombre :");
                nbrut = sc.nextInt();   //demande a l'utilisateur de saisir un nombre
                essais++;
            
                if(nbrut < nbrtire){   //si ce nombre est plus grand que celui tiré au hasard : indice
                    System.out.println("Plus grand!");
                }
                else if(nbrut > nbrtire){   //idem pour plus petit : indice
                    System.out.println("Plus petit!");
                }
                else{   //l'utilisateur trouve le nombre
                    System.out.println("Exact, bien joue! Tu as trouve en "+ essais + " essais");
                }
                
            }
            
            System.out.println("Veux-tu rejouer ? oui ou non.");    //demande si le joueur veut rejouer
            rep = sc.next();
        }
        
    }
    
}
