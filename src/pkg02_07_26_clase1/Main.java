/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg02_07_26_clase1;

import Clases.Persona;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 *
 * @author Jonatan and Gabo
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        BigDecimal altura=new BigDecimal (1.72);
        BigDecimal peso=new BigDecimal (174);
        Persona persona=new Persona(altura,"Juanito tun tun","M",peso,"45-584","64652");
        System.out.println("El nombre es "+persona.getNombre());
        System.out.println("El DPI es "+persona.getDpi());
        System.out.println("El telefono es "+persona.getTelefono());
        System.out.println("La altura es "+persona.getAltura().setScale(2, RoundingMode.CEILING));
        System.out.println("El peso es "+persona.getPeso());
        System.out.println("El genero es "+persona.getGenero());
        
//++++++++++++++++++++++ENVIO DE DOS VALORES A LA CALSE PERSONA++++++++++++++++++++++++++

Persona persona2=new Persona();
persona2.setDpi("3216548");
persona2.setNombre("Daniel Rodriguez");
        System.out.println("El DPI es "+persona2.getDpi());
        System.out.println("El nombre es "+persona2.getNombre());
        
    }
    
}
