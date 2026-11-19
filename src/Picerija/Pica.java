package Picerija;


import java.util.Scanner;

import javax.swing.JOptionPane;



public class Pica {
	static Scanner scan = new Scanner (System.in);
	
	
	
static String pievienotPiedevu() {
	
	
	String Siers = JOptionPane.showInputDialog("Izvēlies Kādu sieru uz picas "
			+ "Mocarella siers\n"
			+ "Parmezāns siers\n");
			
			
	String Gala = JOptionPane.showInputDialog("Izvēlies Kādu sieru uz picas "
	+ "Salami gaļa\n"
	+ "Maltā gaļa\n");
	
	String senes = JOptionPane.showInputDialog("Izvēlies Kādu sieru uz picas "
			+ "Šampinjoni\n"
			+ "Tomāti\n"
			+ "Sarkanie sīpoli");
	
	System.out.println("Veiksmīgi saglabāts!");
	
	return Siers;
	
}

static String izveletiesIzmeru() {
	

	String izmers = JOptionPane.showInputDialog("Izvēlies picas izmēru "
			+ "1- 30\n"
			+ "2- 42\n");
	
	System.out.println("Veiksmīgi saglabāts!");
	return izmers;
}

static String izveletiesMerci() {
	
	
	String merce = JOptionPane.showInputDialog("Izvēlies Mērci uz picas"
			+ "1- Ķiploku mērce\n"
			+ "2- Kečups");
	
	
	System.out.println("Veiksmīgi saglabāts!");
	
	return merce;
}

static double aprekinatCenu() {
	double cena;
	
	return 0;
}
		
	}
