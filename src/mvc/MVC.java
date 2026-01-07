/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mvc;

import controlador.Controlador;
import Modelo.modelo;
import vista.Vista;

/**
 *
 * @author adrgimmun
 */
public class MVC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        modelo mod = new modelo();
        Vista view = new Vista();
        
        Controlador ctrl = new Controlador(view,mod);
        
        ctrl.iniciar();
        
        view.setVisible(true);
        
    }
    
}