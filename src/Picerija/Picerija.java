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
		
		String[] darbibas = {
				"Izveido picu",
				"Izsaukt metodi", 
				"Saglabāt failā",
				"Aizvērt programmu"};
		
			do {
				izvelne = (String) JOptionPane.showInputDialog(null,
						"Izvēlies darbību", "Izvēlne",
						JOptionPane.QUESTION_MESSAGE,
						null, darbibas, darbibas[0]);
				
				if(izvelne == null)
					izvelne = darbibas[darbibas.length-1];
				
				switch(izvelne) {
				case "Izveido picu":
					
					break;
		
	}
	
    }while(!izvelne.equals(darbibas[darbibas.length-1]));
  }
}