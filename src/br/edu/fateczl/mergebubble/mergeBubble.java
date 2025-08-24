package br.edu.fateczl.mergebubble;

public class mergeBubble {
	public mergeBubble() {
		super();
	}
	
	//BubbleSort
	public int[] bubble(int[] vetor) {
		int tamanho = vetor.length;
		
		for(int i = 0; i < tamanho; i++) {
			for(int j = 0; j < tamanho - 1; j++) {
				if(vetor[j] > vetor[j + 1]) {
					int aux = vetor[j];
					vetor[j] = vetor[j + 1];
					vetor[j + 1] = aux;
				}
			}
		}
		
		return vetor;
	}
	
	//MergeSort
	public int[] merge(int[] vetor, int inicio, int fim) {
		if(inicio < fim) {
			int meio = (inicio + fim) / 2;
			
			merge(vetor, inicio, meio);//esquerda
			merge(vetor, meio + 1, fim);//direita
			intercala(vetor, inicio, meio, fim);
		}
		
		return vetor;
	}
	
	private void intercala(int[] vetor, int inicio, int meio, int fim) {
		int[] vetorsub = new int[vetor.length];
		
		for(int i = inicio; i <= fim; i++) {
			vetorsub[i] = vetor[i];
		}
		
		int esq = inicio;
		int dir = meio + 1;
		
		for(int cont = inicio; cont <= fim; cont++) {
			if(esq > meio) {
				vetor[cont] = vetorsub[dir];
				dir++;
			}
			else if(dir > fim) {
				vetor[cont] = vetorsub[esq];
				esq++;
			}
			else if(vetorsub[esq] < vetorsub[dir]) {
				vetor[cont] = vetorsub[esq];
				esq++;
			}
			else {
				vetor[cont] = vetorsub[dir];
				dir++;
			}
		}
	}
}

