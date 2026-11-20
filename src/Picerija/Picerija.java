package Picerija;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class Picerija {
	static Scanner scan = new Scanner (System.in);
	static double aprekinatCenu() {
		return 0;
		
	}
	
	static void pasutit() {
		
	}
	
	static void piegadesAdrese() {
		
	}
	
	static void piegadesCena() {
		
	}
	
		
	public static void main(String[] args) {
		
		
		
		

 String izvele;
		 
	
	        do {

	            izvele = JOptionPane.showInputDialog(
	            		"Picerija\n"
	                    + "1 - Izveidot picu pasūtijumam un saglabāt failā\n"
	                    + "2 - Nolasīt datus no faila\n"
	                    + "3 - Pasūtīt\n"
	                    +"^^ - Apturet");

	            if(izvele == null)
	                izvele = "^^";

	            switch(izvele.toLowerCase()) {

	                case "1":
	                    DarbsArFailu.saglabat();
	                    break;
	                    
	                case "2":
	                	DarbsArFailu.Nolasit();
	                	break;
	                	
	                case "3":
	                	
	                	break;
	                
	               
	                case "^^":
	                    JOptionPane.showMessageDialog(null, "Programma apturēta", "Pazinojums",JOptionPane.INFORMATION_MESSAGE);
	                    break;

	                default:
	                    JOptionPane.showMessageDialog(null, "Darbiba nepastav!","Pazinojums",JOptionPane.INFORMATION_MESSAGE);
	            }

	        } while(!izvele.equalsIgnoreCase("^^"));
	    }
	}
