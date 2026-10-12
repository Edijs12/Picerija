package Picerija;


import java.util.Scanner;



public class Pica {
	static Scanner scan = new Scanner (System.in);
	
	
	
static String pievienotPiedevu() {
	String piedevas;
	
	System.out.println("Izvēlies piedevas uz picas: ");
	piedevas = scan.next();
	
	System.out.println("Veiksmīgi saglabāts!");
	
	return piedevas;
}

static int izveletiesIzmeru() {
	int izmers;
	do {
	System.out.println("Ievadi picas izmēru (30 vai 42): ");
	izmers = scan.nextInt();
	}while(izmers != 30 && izmers != 42);
	
	
	return izmers;
}

static String izveletiesMerci() {
	String merce;
	
	System.out.println("Izvēlies Mērci uz picas: ");
	merce = scan.next();
	
	System.out.println("Veiksmīgi saglabāts!");
	
	return merce;
}

static double aprekinatCenu() {
	double cena;
	
	return 0;
}
		
	}
