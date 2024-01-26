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
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Help_desk {
    
    
      private final static String URL="jdbc:mysql://localhost:3306/helpdesk_db";
    private final static String USER="root";
    private final static String PASSWORD="1958";
     public static Connection getConnection(){
        Connection cnx=null;
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        cnx=DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("Connexion etablie");
    }
      catch(ClassNotFoundException | SQLException ex){
    System.out.println(ex.getMessage());
}
    return cnx;
    
    
}
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         FlatLightLaf.setup();
        //new Employe().setVisible(true);
        /* Loginpage login = new Loginpage(); 
         login.setLocationRelativeTo(null);
         login.setVisible(true);*/
        AdminForm adminform = new AdminForm();
        adminform.setVisible(true);
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
                
    }
    
}
