package dna;
import java.nio.file.*;
import java.util.List;
import java.io.IOException;
import java.io.FileWriter;

public class FitaDnaFinal {
	public static void main(String[] args) {
		
		String fita = null;
		String novaFita = "";
		String[] vetorFita = new String[100];
		String[] vetorNovaFita = new String[100];
		char myChar = 'A';
		String arquivoFonte = "arquivosDNA/dna-9.txt";
		String arquivoResultado = "resultado.txt";
        int numeroLinha = 1;
        int numFitas = 10000;
        int numFitasValidas = 0;
        int numFitasInvalidas = 0;
        String[] vetorNumFitasInvalidas = new String[numFitas];
        
        //Limpa o arquivo resultado
        try (FileWriter fw = new FileWriter(arquivoResultado, false)) {
            System.out.println("Arquivo limpo com sucesso!");
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        System.out.println("Processando arquivo...");
        
        for (numeroLinha = 1; numeroLinha <= numFitas; numeroLinha++) {
        	
        	//Limpa a fita quando o loop começa de novo
        	novaFita = "";

        	// Lê uma das linhas do arquivo e transforma ela em uma string
            try {
                List<String> linhas = Files.readAllLines(Paths.get(arquivoFonte));
                
                if (numeroLinha > 0 && numeroLinha <= linhas.size()) {
                    fita = linhas.get(numeroLinha - 1);
                } else {
                    System.out.println("O arquivo não possui essa linha.");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            
            // Valida a fita.
    		if (fita.matches("[ATGC]+")) {
    			numFitasValidas++;
    			for (int i = 0; i < fita.length(); i++) {
    				myChar = fita.charAt(i);
    				vetorFita[i] = String.valueOf(myChar);
    			}
    			
    			// Caso a fita for válida, cria a nova fita com base na original
    			for (int i = 0; i < fita.length(); i++) {
    				if (vetorFita[i].equals("A")) {
    					vetorNovaFita[i] = "T";
    				}
    				if (vetorFita[i].equals("T")) {
    					vetorNovaFita[i] = "A";
    				}
    				if (vetorFita[i].equals("G")) {
    					vetorNovaFita[i] = "C";
    				}
    				if (vetorFita[i].equals("C")) {
    					vetorNovaFita[i] = "G";
    				}
    			}
    			
    		} else {
    			
    			// Caso a fita for inválida, informa o usuário e anota qual fita
    			numFitasInvalidas++;
    			vetorNumFitasInvalidas[numFitasInvalidas] = "Número " + (numeroLinha) + ": " + fita;
    			novaFita = "****FITA INVALIDA - " + fita;
    		}
    		
    		
    		// Transforma o vetor da nova fita em string
    		for (int i = 0; i < vetorNovaFita.length; i++) {
    			novaFita = novaFita + vetorNovaFita[i];
    		}
    		
    		
    		// Escreve a nova fita no arquivo resultado
    		try (FileWriter writer = new FileWriter(arquivoResultado, true)) {
    			writer.write(novaFita + System.lineSeparator());
    		} catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        
        // Mostra as informações finais
        System.out.print("Total de fitas do arquivo original: ");
        System.out.println(numFitas);
        System.out.print("Número de fitas válidas: ");
        System.out.println(numFitasValidas);
        System.out.print("Número de fitas inválidas: ");
        System.out.println(numFitasInvalidas);
        System.out.print("Lista de fitas inválidas: ");
        for (int i = 1; i <= numFitasInvalidas; i++) {
        	System.out.println(vetorNumFitasInvalidas[i]);
        }
        
	
	}

}
