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
	
 public void PicasLielums(int PicasL) {
	String[] izvele = {"30 cm", "42 cm"};
	
	String izvelne = (String) JOptionPane.showInputDialog(null,
			"Izvēlies picas izmēru", "Izmērs",
			JOptionPane.QUESTION_MESSAGE,
			null, izvele, izvele[0]);
	
	if(izvelne != null) {
		if(izvelne.equals("30 cm")) {
		PicasL = 30;
		} else if(izvelne.equals("42 cm")) {
			PicasL = 42;
		}
	}
 }
 
 public void izveletiesPiedevas(String Piedevas) {
	 
	 Piedevas = JOptionPane.showInputDialog(null,
			 "Ievadi piedevas", "Piedevas",
			 JOptionPane.QUESTION_MESSAGE);
	 
 }
public void izveletiesMerci(String merce) {
	 
	 merce = JOptionPane.showInputDialog(null,
			 "Ievadi mērci", "Mērce",
			 JOptionPane.QUESTION_MESSAGE);
	 
 }

public void AprekinatCenu(double PicasCena, int PicasL, String Piedevas, String merce, boolean Vietas) {
	if(PicasL == 30) {
		PicasCena += 7.50;
	}else if(PicasL == 42) {
		PicasCena+=10.50;
	}
	if(Piedevas != null)
		PicasCena += 1.50;
	if(merce != null)
		PicasCena += 0.80;
	
	if(!Vietas)
		PicasCena += 2.50;
  }
public void izveletiesSanemsanu(boolean Vietas) {
	int izvele = JOptionPane.showConfirmDialog(null,
			"Vai saņemsi uz vietas? (Piegāde +2.50€)", "Saņemšana",
			JOptionPane.YES_NO_OPTION);
	
	if(izvele == JOptionPane.YES_OPTION) {
		Vietas = true;
	} else if(izvele == JOptionPane.NO_OPTION) {
		Vietas = false;
	}
 }

public boolean pasutit(String vards, String piegadesAdrese, String talrunis, boolean Vietas) {
	if(vards == null || vards.trim().isEmpty() || talrunis == null || talrunis.trim().isEmpty()) {
		JOptionPane.showMessageDialog(null,
				"Vispirms ievadi kontaktinformāciju!", "Brīdinājums",
				JOptionPane.WARNING_MESSAGE);
		return false;
	} else if(piegadesAdrese == null || piegadesAdrese.trim().isEmpty()) {
		JOptionPane.showMessageDialog(null,
				"Vispirms ievadi piegādes adresi!", "Brīdinājums",
				JOptionPane.WARNING_MESSAGE);
		return false;
	}
	if(Vietas == true) {
		JOptionPane.showMessageDialog(null,
				"Varēsi saņemt uz vietas kad sūtijums būs gatavs!", "Paziņojums",
				JOptionPane.INFORMATION_MESSAGE);
	}else {
		JOptionPane.showMessageDialog(null,
				"Sūtijums taisās!", "Paziņojums",
				JOptionPane.INFORMATION_MESSAGE);
	}
	return true;
}
public String nolasitAtributus(double PicasCena, int PicasL, String Piedevas, String merce, boolean Vietas, String vards, String talrunis, String piegadesAdrese) {
	return  vards
		    +"\n"+talrunis
		    +"\n"+piegadesAdrese
			+"\nPicas lielums ir "+PicasL
			+"\nPicas piedevas ir "+Piedevas
			+"\nPicas merce ir "+merce
			+"\nPicas cena ir "+PicasCena
			+"\nPicu saņems uz vietas? "+Vietas;
		
		
	
}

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
