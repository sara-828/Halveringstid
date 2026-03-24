/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package halveringstid;

import static java.awt.Color.red;
import java.awt.Graphics;

/**
 *
 * @author sarmo01
 */
public class Cirkel {
    public double x;
    public double y;
    public double gram;
    
    public Cirkel(double x, double y, double gg){
        //this.x = x+50;
        //this.y = y+300;
        this.x = x*5+50;
        this.y = 100-y+200;
        this.gram = 300-y;
        
    }
    
    public void draw(Graphics g){
        
        //g.setColor(color);
        //g.fillOval(startX, startY, radie, radie);
        //g.fillOval(xPos, yPos, radie, radie);
        g.setColor(red);
        g.fillOval((int)x, (int)y, 2, 2);
        System.out.println("x "+x + "y " + y );
        //g.fil
        //g.fillOval(x, y, 1, 1);
        g.drawLine(50, 300, 350, 300);
        g.drawLine(50, (int)gram, 50, 300);
        
        
        
        
    }
    

    
}
