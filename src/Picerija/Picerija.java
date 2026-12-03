package Picerija;

import java.io.File;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;



public class Picerija {
static String virknesParbaude(String zinojums, String noklusejums) {
	String virkne;
	do {
		virkne = JOptionPane.showInputDialog(zinojums, noklusejums);
		if(virkne == null)
			return null;
		
		virkne = virkne.trim();
	}while(!Pattern.matches("^[\\p{L} ]+$", virkne));
	return virkne;
}
static String talrunaParbaude(String zinojums, String noklusejums) {
	String virkne;
	do {
		virkne = JOptionPane.showInputDialog(zinojums, noklusejums);
		if(virkne == null)
			return null;
		
		virkne = virkne.trim();
	}while(!Pattern.matches("^[2, 6]{1}[0-9]{7}$", virkne));
	
	return virkne;
	
}
	public static void main(String[] args) {
		String izvelne, failaNosaukums = 
				System.getProperty("user.home") + File.separator +
				"Desktop" + File.separator + "Sūtijums.txt";
		
		boolean izveidots = false;
		String vards = "";
		String talrunis = "";
		String piegadesAdrese = "";
		int PicasL = 30;
		String Piedevas = "nav";
		String merce = "nav";
		double PicasCena = 0.0;
		boolean Vietas = true;
		
		String[] darbibas = {
				"Ievadi kontaktinformāciju",
				"Veidot sūtijumu", 
				"Saglabāt failā",
				"Nolasīt failu",
				"Aizvērt programmu"};
		
			do {
				izvelne = (String) JOptionPane.showInputDialog(null,
						"Izvēlies darbību", "Izvēlne",
						JOptionPane.QUESTION_MESSAGE,
						null, darbibas, darbibas[0]);
				
				if(izvelne == null)
					izvelne = darbibas[darbibas.length-1];
				
				switch(izvelne) {
				case "Ievadi kontaktinformāciju":
					String v = virknesParbaude("Ievadi savu vārdu", "Pēteris");
					
					String tal = talrunaParbaude("Ievadi telefonas Nr", "28345123");
					
					String pg = JOptionPane.showInputDialog(null, "Ievadi piegādes adresi", "Brīvības iela 1");
					
					if(v == null || tal == null || pg == null)
						break;
					
					if(pg.isEmpty()) {
						JOptionPane.showMessageDialog(null,
								"Vispirms ievadi saņemšanas adresi!",
								"Brīdinājums", JOptionPane.WARNING_MESSAGE);
						break;
					}else 
						JOptionPane.showMessageDialog(null,
								"Kontaktinformācija saglabāta!",
								"Informācija", JOptionPane.INFORMATION_MESSAGE);
					vards = v;
					talrunis = tal;
					piegadesAdrese = pg;
					PicasL = 30;
					Piedevas = "nav";
					merce = "nav";
					PicasCena = Pica.AprekinatCenu(PicasCena, PicasL, Piedevas, merce, Vietas);
					Vietas = true;
					izveidots = true;
					break;
					
				case "Veidot sūtijumu":
					if(izveidots != false) {
					String[] izvMetodi = {"Izvēlies picas izmēru", "Ievadi piedevas", "Ievadi mērci", 
							"Izvēlies saņemšanu", "Aprēķināt picas cenu", "Nolasit picu"};
					
					String metode = (String) JOptionPane.showInputDialog(null,
							"Izvēlies darbību", "Pica",
							JOptionPane.INFORMATION_MESSAGE, null,
							izvMetodi, izvMetodi[0]);
					
					if(metode == null)
						metode = izvMetodi[izvMetodi.length-1];
					
					switch(metode) {
					case "Izvēlies picas izmēru":
						PicasL = Pica.PicasLielums(PicasL);
						break;
						
					case "Ievadi piedevas":
						Piedevas = Pica.izveletiesPiedevas(Piedevas);
						break;
						
					case "Ievadi mērci":
						merce = Pica.izveletiesMerci(merce);
						break;
						
					case "Izvēlies saņemšanu":
						Vietas = Pica.izveletiesSanemsanu(Vietas);
						break;
						
					case "Aprēķināt picas cenu":
						PicasCena = Pica.AprekinatCenu(PicasCena, PicasL, Piedevas, merce, Vietas);
						JOptionPane.showMessageDialog(null,
								"Picas cena ir "+PicasCena,
								"Informācija", JOptionPane.INFORMATION_MESSAGE);
						break;
						
					case "Nolasit picu":
						JOptionPane.showMessageDialog(null, Pica.nolasitAtributus(PicasCena, PicasL, Piedevas, merce, Vietas, vards, talrunis, piegadesAdrese));
						break;
					}
					
					} else {
						JOptionPane.showMessageDialog(null,
								"Vispirms ievadi kontaktinformāciju!", "Brīdinājums",
								JOptionPane.WARNING_MESSAGE);
					}
					break;
				case "Saglabāt failā":
					if(izveidots != false) {
						String info = Pica.nolasitAtributus(PicasCena, PicasL, Piedevas, merce, Vietas, vards, talrunis, piegadesAdrese);
						DarbsArFailu.saglabat(info, failaNosaukums);
					
					}else
						JOptionPane.showMessageDialog(null, 
								"Vispirms izveido sūtijumu!", 
								"Brīdinājums",JOptionPane.WARNING_MESSAGE);
					
					break;
					
				case "Nolasīt failu":
					DarbsArFailu.nolasit(failaNosaukums);
					break;
					
				case "Aizvērt programmu":
					JOptionPane.showMessageDialog(null, "Programma apturēta!", "Informācija", JOptionPane.INFORMATION_MESSAGE);
					break;
				}
			
    }while(!izvelne.equals(darbibas[darbibas.length-1]));
  }
}