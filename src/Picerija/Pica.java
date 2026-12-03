package Picerija;

import javax.swing.JOptionPane;
public class Pica {
	
 public static int PicasLielums(int PicasL) {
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
	return PicasL;
 }
 
 public static String izveletiesPiedevas(String Piedevas) {
	 
	 Piedevas = JOptionPane.showInputDialog(null,
			 "Ievadi piedevas", "Piedevas",
			 JOptionPane.QUESTION_MESSAGE);
	 
	 return Piedevas;
	 
 }
public static String izveletiesMerci(String merce) {
	 
	 merce = JOptionPane.showInputDialog(null,
			 "Ievadi mērci", "Mērce",
			 JOptionPane.QUESTION_MESSAGE);
	 
	 return merce;
 }

public static double AprekinatCenu(double PicasCena, int PicasL, String Piedevas, String merce, boolean Vietas) {
	if(PicasL == 30) {
		PicasCena += 7.50;
	}else if(PicasL == 42) {
		PicasCena+=10.50;
	}
	if(Piedevas != null && !Piedevas.trim().isEmpty() && !Piedevas.trim().equalsIgnoreCase("nav"));
		PicasCena += 1.50;
	if(merce != null && !merce.trim().isEmpty() && !merce.trim().equalsIgnoreCase("nav"))
		PicasCena += 0.80;
	
	if(!Vietas)
		PicasCena += 2.50;
	
	return PicasCena;
  }
public static boolean izveletiesSanemsanu(boolean Vietas) {
	int izvele = JOptionPane.showConfirmDialog(null,
			"Vai saņemsi uz vietas? (Piegāde +2.50€)", "Saņemšana",
			JOptionPane.YES_NO_OPTION);
	
	if(izvele == JOptionPane.YES_OPTION) {
		Vietas = true;
	} else if(izvele == JOptionPane.NO_OPTION) {
		Vietas = false;
	}
	return true;
 }

public static String nolasitAtributus(double PicasCena, int PicasL, String Piedevas, String merce, boolean Vietas, String vards, String talrunis, String piegadesAdrese) {
	return  "Sūtītāja vārds ir "+vards
		    +"\n Sūtītāja tālrunis ir "+talrunis
		    +"\n Sūtītāja piegādes adrese ir "+piegadesAdrese
			+"\nPicas lielums ir "+PicasL + "cm"
			+"\nPicas piedevas ir "+Piedevas
			+"\nPicas merce ir "+merce
			+"\nPicas cena ir "+PicasCena + "€"
			+"\nPicu saņems uz vietas? "+((Vietas) ? "Jā" : "Nē");
  }

}
	