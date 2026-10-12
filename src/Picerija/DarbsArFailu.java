package Picerija;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class DarbsArFailu {

	static void saglabat() {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter("teksts2.txt"))) {
		      bw.write(Pica.izveletiesIzmeru());
		      bw.newLine();  
		      bw.write(Pica.pievienotPiedevu());
		      bw.newLine();
		      bw.write(Pica.izveletiesMerci());
		      System.out.println("Successfully wrote to the file.");
		    } catch (IOException e) {
		      System.out.println("Error writing file.");
		    }
	}
		
	
		
	
	static void Nolasit() {
		
		try (BufferedReader br = new BufferedReader(new FileReader("teksts2.txt"))) {
		      String line;
		      while ((line = br.readLine()) != null) {
		        System.out.println(line);
		      }
		    } catch (IOException e) {
		      System.out.println("Error reading file.");
		    }
	   }
	}
	
	
		
		




