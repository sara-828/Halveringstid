/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package halveringstid;

import java.util.Scanner;

/**
 *
 * @author sarmo01
 */
public class Halveringstid {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner input = new Scanner (System.in);
        
        System.out.println("gram");
        double gram = input.nextDouble();
        System.out.println("halveringstid");
        double halveringstid = input.nextDouble();
        System.out.println("år");
        double år = input.nextDouble();
        
        //N0=gram*2^-år/halveringstid
        //N0 = gram*1/2^år/halveringstid
        double b = år/halveringstid;
        double t = gram*(Math.pow(0.5, b));
        
        System.out.println(t);
        
        for(double i=0; i<=år; i++){
            double k = i/halveringstid;
            
            double c = gram*(Math.pow(0.5, k));
            System.out.println("gram "+c);
            
        }
    }
    
}
