package dna;
import java.util.Scanner;

public class BaseFitaDna {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		boolean FitaValida = true;
		String fita = "CTTCGCAACGGATCGTGAGCAACAGCGTCGCCTTCTTGGTGGAATTCGGTGACCGAAGTAACGATAGATGTTTTCCATCTACTAACCCAAAGCCGTCCGG";
		String[] VetorFita = new String[100];
		String[] VetorNovaFita = new String[100];
		char myChar = 'A';
		
		
		if (fita.matches("[ATGC]+")) {
			System.out.print("Fita valida");
		} else {
			FitaValida = false;
		}
		
		if (FitaValida) {
			for (int i = 0; i < fita.length(); i++) {
				myChar = fita.charAt(i);
				VetorFita[i] = String.valueOf(myChar);
			}
			
			
			for (int i = 0; i < fita.length(); i++) {
				if (VetorFita[i].equals("A")) {
					VetorNovaFita[i] = "T";
				}
				if (VetorFita[i].equals("T")) {
					VetorNovaFita[i] = "A";
				}
				if (VetorFita[i].equals("G")) {
					VetorNovaFita[i] = "C";
				}
				if (VetorFita[i].equals("C")) {
					VetorNovaFita[i] = "G";
				}
			}
			
			
			System.out.println();
			for (int i = 0; i < fita.length(); i++) {
				System.out.print(VetorFita[i] + "|");
			}
			System.out.println();
			for (int i = 0; i < fita.length(); i++) {
				System.out.print(VetorNovaFita[i] + "|");
			}
		} else {
			System.out.println("****FITA INVALIDA - " + fita);
		}
		
		
		
		
		
		in.close();
	}

}
