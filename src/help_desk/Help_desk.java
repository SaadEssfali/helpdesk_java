/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package help_desk;

/**
 *
 * @author saad
 */
import com.formdev.flatlaf.FlatLightLaf;
public class Help_desk {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         FlatLightLaf.setup();
         new Loginpage().setVisible(true); 
    }
    
}
